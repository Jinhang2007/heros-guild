package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Item;
import seng201.team0.services.GameEnvironment;

import java.io.IOException;

/**
 * Controller for the guild overview screen.
 * GuildOverview 界面的控制器。
 */
public class GuildOverviewController {

    /**
     * The label that displays the guild name.
     * 显示公会名称的标签。
     */
    @FXML
    private Label guildNameLabel;


    /**
     * The label that displays the guild gold amount.
     * 显示公会金币数量的标签。
     */
    @FXML
    private Label goldLabel;

    /**
     * The list view that displays the main party.
     * 显示主队伍的列表视图。
     */
    @FXML
    private ListView<Adventurer> partyListView;


    /**
     * The list view that displays inventory items.
     * 显示库存物品的列表视图。
     */
    @FXML
    private ListView<Item> inventoryListView;


    /**
     * The label used to show feedback messages.
     * 用于显示提示信息的标签。
     */
    @FXML
    private Label messageLabel;


    /**
     * The list view that displays reserve adventurers.
     * 显示后备勇者的列表视图。
     */
    @FXML
    private ListView<Adventurer> reserveListView;

    /**
     * The current game environment shared by this screen.
     * 当前界面使用的游戏环境对象。
     */
    private GameEnvironment gameEnvironment;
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
    public void init(GameEnvironment gameEnvironment, Stage stage) { //使用当前游戏环境初始化公会总览界面
        this.gameEnvironment = gameEnvironment; //当前游戏环境
        this.stage = stage; //当前窗口
        updateDisplay();
    }


    /**
     * Updates the text and list components on this screen.
     * 更新当前界面上的文字和列表组件。
     */
    private void updateDisplay() { //更新工会信息 与maingame用法一致 但是不用那么多
        guildNameLabel.setText("Guild: " + gameEnvironment.getGuild().getGuildName());
        goldLabel.setText("Gold: " + gameEnvironment.getGuild().getGold());

        partyListView.getItems().clear(); // 更新主队伍列表
        partyListView.getItems().addAll(gameEnvironment.getGuild().getMainParty());

        reserveListView.getItems().clear(); //更新 reserve 队伍列表
        reserveListView.getItems().addAll(gameEnvironment.getGuild().getReserves());


        inventoryListView.getItems().clear();// 更新物品栏列表
        inventoryListView.getItems().addAll(gameEnvironment.getGuild().getInventory());
    }


    /**
     * Handles using the selected item on the selected adventurer.
     * 处理将选中物品用于选中勇者的操作。
     *
     *
     * Handles using the selected item on the selected adventurer.
     * The structure of this method was planned with assistance from ChatGPT
     * and then reviewed, adapted, and tested by the team.
     */
    @FXML
    private void onUseItem() { //当玩家点击 Use Selected Item 按钮时调用。
        // First try to get the selected adventurer from the main party.
        // 先尝试获取 main party 里选中的勇者。
        Adventurer selectedAdventurer = partyListView.getSelectionModel().getSelectedItem();

        // If no adventurer is selected in the main party,
        // try to get the selected adventurer from reserves.
        // 如果 main party 没有选中勇者，就尝试从 reserves 里获取。
        if (selectedAdventurer == null) {
            selectedAdventurer = reserveListView.getSelectionModel().getSelectedItem();
        }

        // Get the selected item from the inventory list.
        // 获取玩家选中的物品。
        Item selectedItem = inventoryListView.getSelectionModel().getSelectedItem();

        // If no adventurer is selected, stop the method.
        // 如果没有选中勇者，就提示玩家先选择勇者。
        if (selectedAdventurer == null) {
            messageLabel.setText("Please select an adventurer from the main party or reserves.");
            return;
        }

        // If no item is selected, stop the method.
        // 如果没有选中物品，就提示玩家先选择物品。
        if (selectedItem == null) {
            messageLabel.setText("Please select an item.");
            return;
        }

        String itemName = selectedItem.getName();

        // Healing Potion restores stamina.
        // Healing Potion 用来恢复体力。
        if (itemName.equals("Healing Potion")) {
            selectedAdventurer.restoreStamina(30);
            gameEnvironment.getGuild().removeItem(selectedItem);
            updateDisplay();

            messageLabel.setText("Used Healing Potion on " + selectedAdventurer.getName()
                    + ". Stamina increased by 30.");

            // Rookie Sword gives a small perception boost.
            // Rookie Sword 给较小的 perception 提升。
        } else if (itemName.equals("Rookie Sword")) {
            selectedAdventurer.increasePerception(5);
            gameEnvironment.getGuild().removeItem(selectedItem);
            updateDisplay();

            messageLabel.setText("Used Rookie Sword on " + selectedAdventurer.getName()
                    + ". Perception increased by 5.");

            // Iron Sword gives a stronger perception boost than Rookie Sword.
            // Iron Sword 比 Rookie Sword 提供更强的 perception 提升。
        } else if (itemName.equals("Iron Sword")) {
            selectedAdventurer.increasePerception(8);
            gameEnvironment.getGuild().removeItem(selectedItem);
            updateDisplay();

            messageLabel.setText("Used Iron Sword on " + selectedAdventurer.getName()
                    + ". Perception increased by 8.");

            // Magic Tome gives a medium perception boost.
            // Magic Tome 给中等 perception 提升。
        } else if (itemName.equals("Magic Tome")) {
            selectedAdventurer.increasePerception(10);
            gameEnvironment.getGuild().removeItem(selectedItem);
            updateDisplay();

            messageLabel.setText("Used Magic Tome on " + selectedAdventurer.getName()
                    + ". Perception increased by 10.");

            // Magic Wand gives the strongest perception boost.
            // Magic Wand 给最强的 perception 提升。
        } else if (itemName.equals("Magic Wand")) {
            selectedAdventurer.increasePerception(15);
            gameEnvironment.getGuild().removeItem(selectedItem);
            updateDisplay();

            messageLabel.setText("Used Magic Wand on " + selectedAdventurer.getName()
                    + ". Perception increased by 15.");

        } else {
            messageLabel.setText("This item cannot be used yet.");
        }
    }


    /**
     * Handles retiring the selected adventurer.
     * 处理退休选中勇者的操作。
     */
    @FXML
    private void onRetireAdventurer() { //可以退休 main party 或 reserves 里选中的勇者。
        // 先尝试获取 main party 里选中的勇者。
        Adventurer selectedAdventurer = partyListView.getSelectionModel().getSelectedItem();

        // 如果 main party 没选中，就尝试获取 reserves 里选中的勇者。
        if (selectedAdventurer == null) {
            selectedAdventurer = reserveListView.getSelectionModel().getSelectedItem();
        }

        // 如果两个列表都没有选中勇者，就提示玩家
        if (selectedAdventurer == null) {
            messageLabel.setText("Please select an adventurer from the main party or reserves.");
            return;
        }

        // 尝试退休选中的勇者。
        boolean retired = gameEnvironment.getGuild().retireAdventurer(selectedAdventurer);

        if (retired) {
            updateDisplay();
            messageLabel.setText(selectedAdventurer.getName() + " has retired.");
        } else {
            messageLabel.setText("Could not retire adventurer. The guild and main party must keep at least one adventurer.");
        }
    }


    /**
     * Handles the on move to reserves action.
     * 处理 onMoveToReserves 相关操作。
     */
    @FXML
    private void onMoveToReserves() { //把选中的勇者从 main party 移到 reserves。
        // 获取主队伍里选中的勇者。
        Adventurer selectedAdventurer = partyListView.getSelectionModel().getSelectedItem();

        // 如果没有选中勇者，就提示玩家。
        if (selectedAdventurer == null) {
            messageLabel.setText("Please select an adventurer from the main party.");
            return;
        }

        // 尝试把勇者移动到 reserves。
        boolean moved = gameEnvironment.getGuild().moveToReserves(selectedAdventurer);

        if (moved) {
            updateDisplay();
            messageLabel.setText(selectedAdventurer.getName() + " moved to reserves.");
        } else {
            messageLabel.setText("Could not move adventurer. Main party must keep at least one adventurer, and reserves can have at most 5.");
        }
    }


    /**
     * Handles the on move to main party action.
     * 处理 onMoveToMainParty 相关操作。
     */
    @FXML
    private void onMoveToMainParty() { // 把选中的勇者从 reserves 移回 main party。
        // 获取 reserves 里选中的勇者。
        Adventurer selectedAdventurer = reserveListView.getSelectionModel().getSelectedItem();

        // 如果没有选中勇者，就提示玩家。
        if (selectedAdventurer == null) {
            messageLabel.setText("Please select an adventurer from reserves.");
            return;
        }

        // 尝试把勇者移回 main party。
        boolean moved = gameEnvironment.getGuild().moveToMainParty(selectedAdventurer);

        if (moved) {
            updateDisplay();
            messageLabel.setText(selectedAdventurer.getName() + " moved to main party.");
        } else {
            messageLabel.setText("Could not move adventurer. Main party can have at most 5 adventurers.");
        }
    }


    /**
     * Handles the button used to return to the main game screen.
     * 处理返回主游戏界面的按钮。
     */
    @FXML
    private void onBackToMain() { //返回MainGame的按钮
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/mainScreen.fxml"));
            Parent root = loader.load();

            MainGameController controller = loader.getController();
            controller.init(gameEnvironment, stage);

            Scene scene = new Scene(root, 700, 550);
            stage.setScene(scene);
            stage.setTitle("Hero Guild Against The Demon King");
        } catch (IOException e) {
            messageLabel.setText("Could not return to main game.");
        }
    }
}