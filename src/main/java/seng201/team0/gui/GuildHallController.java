package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import seng201.team0.models.Adventurer;
import seng201.team0.services.GameEnvironment;

import java.io.IOException;

/**
 * Controller for the guild hall screen.
 * GuildHall 界面的控制器。
 */
public class GuildHallController {

    /**
     * The label that displays the guild gold amount.
     * 显示公会金币数量的标签。
     */
    @FXML
    private Label goldLabel;

    /**
     * The list view that displays adventurers available for hire.
     * 显示可招募勇者的列表视图。
     */
    @FXML
    private ListView<Adventurer> hireableListView;

    /**
     * The label that displays selected adventurer details.
     * 显示选中勇者详情的标签。
     */
    @FXML
    private Label adventurerInfoLabel;

    /**
     * The button used to hire the selected adventurer.
     * 用于招募选中勇者的按钮。
     */
    @FXML
    private Button hireButton;

    /**
     * The label used to show feedback messages.
     * 用于显示提示信息的标签。
     */
    @FXML
    private Label messageLabel;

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
    public void init(GameEnvironment gameEnvironment, Stage stage) { //初始化 Guild Hall 页面。
        this.gameEnvironment = gameEnvironment;
        this.stage = stage;

        updateDisplay();
    }

    /**
     * Updates the text and list components on this screen.
     * 更新当前界面上的文字和列表组件。
     */
    private void updateDisplay() {
        goldLabel.setText("Gold: " + gameEnvironment.getGuild().getGold());

        hireableListView.getItems().setAll(gameEnvironment.getHireableAdventurers()); // // 把当前可招募勇者列表显示到 ListView 里

        hireButton.setDisable(true); // 默认没有选中任何勇者，所以招募按钮先禁用
        adventurerInfoLabel.setText("Select an adventurer to see details.");
    }

    /**
     * Updates the screen when an adventurer is selected.
     * 在玩家选择勇者后更新界面。
     */
    @FXML
    private void onAdventurerSelected() {
        Adventurer selected = hireableListView.getSelectionModel().getSelectedItem();
        // 当玩家点击/选择一个可招募勇者时调用。
        if (selected == null) {
            hireButton.setDisable(true);
            adventurerInfoLabel.setText("Select an adventurer to see details.");
            return;
        }

        adventurerInfoLabel.setText(
                "Name: " + selected.getName()
                        + "\nStamina: " + selected.getStamina()
                        + "\nPerception: " + selected.getPerception()
                        + "\nHiring Cost: " + selected.getHiringCost()
                        + "\nPay: " + selected.getPay()
        );
        // 选中勇者后，允许点击招募按钮
        hireButton.setDisable(false);
    }

    /**
     * Handles hiring the selected adventurer.
     * 处理招募选中勇者的操作。
     */
    @FXML //当玩家点击 Hire Adventurer 按钮时调用。
    private void onHireAdventurer() {
        Adventurer selected = hireableListView.getSelectionModel().getSelectedItem();
        // 如果没有选中勇者，不能招募
        if (selected == null) {
            messageLabel.setText("Please select an adventurer.");
            return;
        }
        // 调用 GameEnvironment 里的 hireAdventurer 方法处理招募逻辑
        // 里面会检查：
        // 1. 金币够不够
        // 2. main party 是否已经满了
        // 3. 招募成功后扣钱并加入 main party
        boolean hired = gameEnvironment.hireAdventurer(selected);

        if (hired) {
            messageLabel.setText("Hired " + selected.getName() + ".");
            // 招募成功后刷新页面：
            // gold 会减少
            // hireable list 会移除被招募的勇者
            updateDisplay();
        } else {
            // 招募失败通常是因为金币不够，或者 main party 已经 5 人
            messageLabel.setText("Could not hire adventurer. Check your gold or party size.");
        }
    }

    /**
     * Handles the button used to return to the main game screen.
     * 处理返回主游戏界面的按钮。
     */
    @FXML
    private void onBackToMain() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/mainScreen.fxml"));
            Parent root = loader.load();

            MainGameController controller = loader.getController();
            controller.init(gameEnvironment, stage);

            Scene scene = new Scene(root, 700, 550);
            stage.setScene(scene);
            stage.setTitle("Main Game");

        } catch (IOException e) {
            messageLabel.setText("Could not return to main screen.");
        }
    }
}
