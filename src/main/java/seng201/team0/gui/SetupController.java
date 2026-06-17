package seng201.team0.gui;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import seng201.team0.models.Adventurer;
import seng201.team0.services.GameEnvironment;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


/**
 * Controller for the setup screen.
 * Setup 界面的控制器。
 */
public class SetupController {
    /**
     * The text field used to enter the guild name.
     * 用于输入公会名称的文本框。
     */
    @FXML
    private TextField guildNameField;

    /**
     * The combo box used to choose the number of expeditions.
     * 用于选择探险次数的下拉框。
     */
    @FXML
    private ComboBox<Integer> expeditionCountBox;

    /**
     * The choice box used to choose the difficulty.
     * 用于选择难度的选项框。
     */
    @FXML
    private ChoiceBox<String> difficultyChoiceBox;

    /**
     * The combo box used to choose the first starting hero.
     * 用于选择第一个初始英雄的下拉框。
     */
    @FXML
    private ComboBox<String> hero1Box;

    /**
     * The combo box used to choose the second starting hero.
     * 用于选择第二个初始英雄的下拉框。
     */
    @FXML
    private ComboBox<String> hero2Box;

    /**
     * The combo box used to choose the third starting hero.
     * 用于选择第三个初始英雄的下拉框。
     */
    @FXML
    private ComboBox<String> hero3Box;

    /**
     * The label used to display setup validation errors.
     * 用于显示设置页面错误提示的标签。
     */
    @FXML
    private Label errorLabel;

    /**
     * The JavaFX stage used to change screens.
     * 用于切换界面的 JavaFX stage。
     */
    private Stage stage;

    /**
     * Initialises the setup screen after the FXML file is loaded.
     * FXML 文件加载后初始化设置界面。
     */
    @FXML
    public void initialize() {
        expeditionCountBox.getItems().addAll(5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15);
        difficultyChoiceBox.getItems().addAll("Normal", "Hard");
        hero1Box.getItems().addAll("Warrior", "Archer", "Mage", "Priest", "Rogue");
        hero2Box.getItems().addAll("Warrior", "Archer", "Mage", "Priest", "Rogue");
        hero3Box.getItems().addAll("Warrior", "Archer", "Mage", "Priest", "Rogue");

    }

    /**
     * Handles the button used to start the game after setup.
     * 处理设置完成后开始游戏的按钮。
     */
    @FXML
    private void onBeginQuest() {
        String guildName = guildNameField.getText();
        Integer expeditionCount = expeditionCountBox.getValue();
        String difficulty = difficultyChoiceBox.getValue();
        String hero1 = hero1Box.getValue();
        String hero2 = hero2Box.getValue();
        String hero3 = hero3Box.getValue();

        if (guildName == null || guildName.isBlank()) {
            errorLabel.setText("Please enter a guild name.");
            return;
        }
        if (guildName.length() < 3 || guildName.length() > 15) {
            errorLabel.setText("Guild name must be 3-15 characters.");
            return;
        }
        if (!guildName.matches("[A-Za-z0-9]+")) {
            errorLabel.setText("Guild name can not include special characters");
            return;
        }
        if (expeditionCount == null) {
            errorLabel.setText("Please choose number of expeditions.");
            return;
        }
        if (difficulty == null) {
            errorLabel.setText("Please set a difficulty.");
            return;
        }
        if (hero1 == null || hero2 == null || hero3 == null) {
            errorLabel.setText("Please choose 3 heroes.");
            return;
        }
        if (hero1.equals(hero2) || hero1.equals(hero3) || hero2.equals(hero3)) {
            errorLabel.setText("Please don't choose same hero.");
            return;
        }
        //根据setup界面中的选择创建新的游戏环境 Create a new game environment using the setup choices.
        GameEnvironment gameEnvironment = new GameEnvironment(guildName, expeditionCount, difficulty);
        //创建并加入玩家选择的三个初始勇者 Create and add the three selected starting adventurers.
        gameEnvironment.addStartingAdventurer(createAdventurer(hero1));
        gameEnvironment.addStartingAdventurer(createAdventurer(hero2));
        gameEnvironment.addStartingAdventurer(createAdventurer(hero3));

        openMainGameScreen(gameEnvironment);
    }
    /**
     * Initialises this controller with the required game data.
     * 使用需要的游戏数据初始化该控制器。
     *
     * @param stage the stage value used by this method
     *        本方法使用的 stage 参数
     */
    public void init(Stage stage) {
        this.stage = stage;
    }

    /**
     * Creates an adventurer from the selected hero type.
     * 根据选择的英雄类型创建勇者。
     *
     * @param heroType the hero type value used by this method
     *        本方法使用的 heroType 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    private Adventurer createAdventurer(String heroType) {
        if (heroType.equals("Warrior")) {
            return new Adventurer("Warrior", 90, 40, 30, 10);
        }
        if (heroType.equals("Archer")) {
            return new Adventurer("Archer", 70, 70, 25, 9);
        }
        if (heroType.equals("Mage")) {
            return new Adventurer("Mage", 50, 90, 35, 12);
        }
        if (heroType.equals("Priest")) {
            return new Adventurer("Priest", 60, 80, 30, 10);
        }
        if (heroType.equals("Rogue")) {
            return new Adventurer("Rogue", 65, 85, 35, 9);
        }
        return null;

    }
    /**
     * Opens the main game screen.
     * 打开主游戏界面。
     *
     * @param gameEnvironment the game environment value used by this method
     *        本方法使用的 gameEnvironment 参数
     */
    private void openMainGameScreen(GameEnvironment gameEnvironment) { //界面跳转
        try { //找到 mainScreen.fxml，加载这个页面，JavaFX 自动创建 MainGameController，我们拿到这个 controller把 gameEnvironment 传进去

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/mainScreen.fxml"));
            Parent root = loader.load();

            MainGameController controller = loader.getController();
            controller.init(gameEnvironment, stage);

            Scene scene = new Scene(root, 700, 500);
            stage.setScene(scene);
            stage.setTitle("Hero Guild Against The Demon King");
        } catch (IOException e) {
            errorLabel.setText("Can not open main game screen.");
        }
    }
}
