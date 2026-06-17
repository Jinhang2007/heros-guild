package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import seng201.team0.models.Adventurer;
import seng201.team0.services.GameEnvironment;
import seng201.team0.models.Item;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
//主界面的控制器
/**
 * Controller for the main game screen.
 * MainGame 界面的控制器。
 */
public class MainGameController {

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
     * The label that displays the current round.
     * 显示当前轮数的标签。
     */
    @FXML
    private Label roundLabel;

    /**
     * The label that displays remaining expeditions.
     * 显示剩余探险次数的标签。
     */
    @FXML
    private Label remainingExpeditionsLabel;

    /**
     * The list view that displays the main party.
     * 显示主队伍的列表视图。
     */
    @FXML
    private ListView<Adventurer> partyListView;

    /**
     * The label used to show feedback messages.
     * 用于显示提示信息的标签。
     */
    @FXML
    private Label messageLabel;

    /**
     * The list view that displays inventory items.
     * 显示库存物品的列表视图。
     */
    @FXML
    private ListView<Item> inventoryListView;

    /**
     * The label that displays total party pay.
     * 显示队伍总工资的标签。
     */
    @FXML
    private Label partyPayLabel;

    /**
     * The label that displays the selected difficulty.
     * 显示所选难度的标签。
     */
    @FXML
    private Label difficultyLabel;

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
    public void init(GameEnvironment gameEnvironment,Stage stage) { //使用当前游戏环境初始化游戏主界面 Initialises the main game screen with the current game environment.
        this.gameEnvironment = gameEnvironment; //把外面传进来的 gameEnvironment，保存到这个 controller 里面，以后按钮方法updateDisplay() 都能用它
        this.stage = stage;
        updateDisplay();
    }

    /**
     * Updates the text and list components on this screen.
     * 更新当前界面上的文字和列表组件。
     */
    private void updateDisplay() { //根据当前游戏数据更新文字，显示队伍列表 Updates all labels and the party list using the current game data.
        guildNameLabel.setText("Guild: " + gameEnvironment.getGuild().getGuildName());
        goldLabel.setText("Gold: " + gameEnvironment.getGuild().getGold());
        difficultyLabel.setText("Difficulty: " + gameEnvironment.getGuild().getDifficulty());
        roundLabel.setText("Round: " + gameEnvironment.getCurrentRound());
        partyPayLabel.setText("Party Pay: " + gameEnvironment.getGuild().getTotalPartyPay());
        remainingExpeditionsLabel.setText("Remaining Expeditions: " + gameEnvironment.getRemainingExpeditions());
        //刷新界面上显示的主队伍列表 Refresh the party list shown on the screen.
        partyListView.getItems().clear();
        partyListView.getItems().addAll(gameEnvironment.getGuild().getMainParty());

        inventoryListView.getItems().clear();
        inventoryListView.getItems().addAll(gameEnvironment.getGuild().getInventory());
    }



    /**
     * Opens the guild overview screen.
     * 打开公会总览界面。
     */
    @FXML
    private void onOpenGuildOverview() { //跳转guildOverview的按钮
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/guildOverview.fxml"));
            Parent root = loader.load();

            GuildOverviewController controller = loader.getController();
            controller.init(gameEnvironment, stage);

            Scene scene = new Scene(root, 700, 550);
            stage.setScene(scene);
            stage.setTitle("Guild Overview");
        } catch (IOException e) {
            messageLabel.setText("Could not open guild overview.");
        }
    }


    /**
     * Opens the market screen.
     * 打开市场界面。
     */
    @FXML
    private void onOpenMarket() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/market.fxml"));
            Parent root = loader.load();

            MarketController controller = loader.getController();
            controller.init(gameEnvironment, stage);

            Scene scene = new Scene(root, 700, 550);
            stage.setScene(scene);
            stage.setTitle("Market");
        } catch (IOException e) {
            messageLabel.setText("Could not open market.");
        }
    }


    /**
     * Opens the expedition selection screen.
     * 打开探险选择界面。
     */
    @FXML
    private void onChooseExpedition() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/expedition.fxml"));
            Parent root = loader.load();

            ExpeditionController controller = loader.getController();
            controller.init(gameEnvironment, stage);

            Scene scene = new Scene(root, 700, 550);
            stage.setScene(scene);
            stage.setTitle("Choose Expedition");
        } catch (IOException e) {
            messageLabel.setText("Could not open expedition screen.");
        }
    }

    /**
     * Opens the guild hall screen.
     * 打开公会大厅界面。
     */
    @FXML
    private void onOpenGuildHall() { //打开 Guild Hall 招募页面。
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/guildHall.fxml"));
            Parent root = loader.load();

            GuildHallController controller = loader.getController();
            controller.init(gameEnvironment, stage);

            Scene scene = new Scene(root, 700, 550);
            stage.setScene(scene);
            stage.setTitle("Guild Hall");

        } catch (IOException e) {
            messageLabel.setText("Could not open guild hall.");
        }
    }

}
