package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import seng201.team0.models.Item;
import seng201.team0.services.GameEnvironment;
import seng201.team0.services.MarketService;

/**
 * Controller for the market screen.
 * Market 界面的控制器。
 */
public class MarketController {

    /**
     * The list view that displays market items.
     * 显示市场商品的列表视图。
     */
    @FXML private ListView<Item> itemListView;
    /**
     * The label that displays the guild gold amount.
     * 显示公会金币数量的标签。
     */
    @FXML private Label goldLabel;
    /**
     * The label that displays selected item details.
     * 显示选中物品详情的标签。
     */
    @FXML private Label itemDescriptionLabel;
    /**
     * The button used to buy the selected item.
     * 用于购买选中物品的按钮。
     */
    @FXML private Button buyButton;
    /**
     * The list view that displays inventory items.
     * 显示库存物品的列表视图。
     */
    @FXML private ListView<Item> inventoryListView;
    /**
     * The button used to sell the selected item.
     * 用于卖出选中物品的按钮。
     */
    @FXML private Button sellButton;

    /**
     * The current game environment shared by this screen.
     * 当前界面使用的游戏环境对象。
     */
    private GameEnvironment gameEnvironment;
    /**
     * The service object that manages market logic.
     * 负责管理市场逻辑的服务对象。
     */
    private MarketService marketService;
    /**
     * The JavaFX stage used to change screens.
     * 用于切换界面的 JavaFX stage。
     */
    private Stage stage;


    /**
     * Initialises this controller with the required game data.
     * 使用需要的游戏数据初始化该控制器。
     *
     * @param gameEnvironment the game environment value used by this method
     *        本方法使用的 gameEnvironment 参数
     * @param stage the stage value used by this method
     *        本方法使用的 stage 参数
     */
    public void init(GameEnvironment gameEnvironment, Stage stage) { //初始化方法，由 GameEnvironment 在切换页面时调用
        this.gameEnvironment = gameEnvironment;
        this.marketService = gameEnvironment.getMarketService();
        this.stage = stage;
        updateUI();
    }


    /**
     * Updates the text and list components on this screen.
     * 更新当前界面上的文字和列表组件。
     */
    private void updateUI() {
        goldLabel.setText("Gold: " + gameEnvironment.getGuild().getGold());

        itemListView.getItems().setAll(marketService.getCurrentItems());
        inventoryListView.getItems().setAll(gameEnvironment.getGuild().getInventory());

        buyButton.setDisable(true);
        sellButton.setDisable(true);
    }



    /**
     * Updates the screen when a market item is selected.
     * 在玩家选择市场物品后更新界面。
     */
    @FXML
    public void onItemSelected() {
        Item selected = itemListView.getSelectionModel().getSelectedItem();

        inventoryListView.getSelectionModel().clearSelection();
        sellButton.setDisable(true);

        if (selected != null) {
            itemDescriptionLabel.setText(
                    selected.getDescription()
                            + "\nPrice: " + selected.getPrice()
            );
            buyButton.setDisable(false);
        }
    }



    /**
     * Updates the screen when an inventory item is selected.
     * 在玩家选择库存物品后更新界面。
     */
    @FXML
    private void onInventoryItemSelected() { //当玩家在 inventory 列表里选择一个物品时调用。
        // Get the item selected from the player's inventory.
        // 获取玩家在 inventoryListView 中选中的物品。
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();

        // Clear the selected market item.
        // 清除 market item 的选择，避免同时选中买和卖的物品。
        itemListView.getSelectionModel().clearSelection();

        // Disable the buy button because the player is now selecting an inventory item.
        // 因为玩家现在选的是 inventory 里的物品，所以禁用购买按钮。
        buyButton.setDisable(true);

        // If no inventory item is selected, disable the sell button and stop.
        // 如果没有选中 inventory 物品，就禁用卖出按钮并停止方法。
        if (selected == null) {
            sellButton.setDisable(true);
            return;
        }

        // The sell price is half of the original item price.
        // 卖出价格是物品原价的一半。
        int sellPrice = selected.getPrice() / 2;

        // Show the selected item's name, description, and sell price.
        // 显示选中物品的名称、描述和卖出价格。
        itemDescriptionLabel.setText(
                selected.getName()
                        + "\n" + selected.getDescription()
                        + "\nSell Price: " + sellPrice
        );

        // Enable the sell button because a valid inventory item is selected.
        // 因为已经选中了有效的 inventory 物品，所以启用卖出按钮。
        sellButton.setDisable(false);
    }

    /**
     * Handles buying the selected market item.
     * 处理购买选中市场物品的操作。
     */
    @FXML
    public void handleBuyAction() {
        Item selected = itemListView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            itemDescriptionLabel.setText("Please select an item.");
            return;
        }

        boolean bought = marketService.purchaseItem(gameEnvironment.getGuild(), selected);

        if (bought) {
            itemDescriptionLabel.setText("Bought " + selected.getName() + ".");
            buyButton.setDisable(true);
        } else {
            itemDescriptionLabel.setText("Not enough gold to buy " + selected.getName() + ".");
        }

        updateUI();
    }


    /**
     * Handles selling the selected inventory item.
     * 处理卖出选中库存物品的操作。
     */
    @FXML
    private void handleSellAction() { //当玩家点击 Sell Selected Item 按钮时调用。
        // Get the selected item from the player's inventory.
        // 获取玩家在 inventory 里选中的物品。
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();

        // If no item is selected, show a message and stop the method.
        // 如果没有选中物品，就显示提示并停止方法。
        if (selected == null) {
            itemDescriptionLabel.setText("Please select an item from your inventory.");
            return;
        }

        // Try to sell the selected item.
        // 调用 MarketService 里的 sellItem 方法尝试卖出物品。
        boolean sold = marketService.sellItem(gameEnvironment.getGuild(), selected);

        // If the item was sold successfully, show a success message.
        // 如果卖出成功，显示成功提示。
        if (sold) {
            itemDescriptionLabel.setText("Sold " + selected.getName() + ".");

        } else {
            // If selling failed, show an error message.
            // 如果卖出失败，显示失败提示。
            itemDescriptionLabel.setText("Could not sell this item.");
        }

        // Refresh the market screen after selling.
        // 卖出后刷新页面：
        // 1. gold 会增加
        // 2. inventory 里的物品会消失
        // 3. sell button 会重新 disable
        updateUI();
    }




    /**
     * Handles the button used to return to the main game screen.
     * 处理返回主游戏界面的按钮。
     */
    @FXML
    private void onBackToMain() { //处理返回主游戏界面的按钮。
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/mainScreen.fxml"));
            Parent root = loader.load();

            MainGameController controller = loader.getController();
            controller.init(gameEnvironment, stage);

            Scene scene = new Scene(root, 700, 550);
            stage.setScene(scene);
            stage.setTitle("Hero Guild Against The Demon King");
        } catch (IOException e) {
            itemDescriptionLabel.setText("Could not return to main game.");
        }
    }
}
