package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import seng201.team0.models.Expedition;
import seng201.team0.services.GameEnvironment;
import seng201.team0.models.Adventurer;
import java.util.List;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;
import java.util.Random;

import java.io.IOException;

/**
 * Controller for the expedition screen.
 * Expedition 界面的控制器。
 */
public class ExpeditionController {

    /**
     * The label that displays the guild gold amount.
     * 显示公会金币数量的标签。
     */
    @FXML
    private Label goldLabel;

    /**
     * The label that displays remaining expeditions.
     * 显示剩余探险次数的标签。
     */
    @FXML
    private Label remainingExpeditionsLabel;

    /**
     * The list view that displays available expeditions.
     * 显示可选探险任务的列表视图。
     */
    @FXML
    private ListView<Expedition> expeditionListView;

    /**
     * The label that displays selected expedition details.
     * 显示选中探险任务详情的标签。
     */
    @FXML
    private Label expeditionInfoLabel;

    /**
     * The button used to start the selected expedition.
     * 用于开始选中探险任务的按钮。
     */
    @FXML
    private Button startExpeditionButton;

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
    public void init(GameEnvironment gameEnvironment, Stage stage) { //使用当前游戏环境初始化出征任务界面。
        this.gameEnvironment = gameEnvironment;
        this.stage = stage;
        updateDisplay();
    }


    /**
     * Updates the text and list components on this screen.
     * 更新当前界面上的文字和列表组件。
     */
    private void updateDisplay() { //根据当前游戏数据更新出征任务界面
        goldLabel.setText("Gold: " + gameEnvironment.getGuild().getGold());
        remainingExpeditionsLabel.setText("Remaining Expeditions: " + gameEnvironment.getRemainingExpeditions());

        expeditionListView.getItems().clear();
        expeditionListView.getItems().addAll(gameEnvironment.getAvailableExpeditions());

        startExpeditionButton.setDisable(true);
    }



    /**
     * Updates the screen when an expedition is selected.
     * 在玩家选择探险任务后更新界面。
     */
    @FXML
    private void onExpeditionSelected() {
        // 获取玩家选中的 expedition。
        Expedition selected = expeditionListView.getSelectionModel().getSelectedItem();

        // 如果没有选中 expedition，就禁用开始按钮。
        if (selected == null) {
            startExpeditionButton.setDisable(true);
            expeditionInfoLabel.setText("Select an expedition to see details.");
            return;
        }

        int rewardGold = selected.getRewardGold();

        // Hard 难度下 reward 降低到 80%。
        if ("Hard".equals(gameEnvironment.getGuild().getDifficulty())) {
            rewardGold = rewardGold * 80 / 100;
        }

        // 显示 expedition 的详细信息。
        expeditionInfoLabel.setText(
                "Required Perception: " + selected.getRequiredSkill()
                        + "\nReward Gold: " + rewardGold
                        + "\nStamina Cost: " + selected.getStaminaCost()
        );

        // 选中有效 expedition 后，启用开始按钮。
        startExpeditionButton.setDisable(false);
    }
     //开始玩家选择的 expedition。
     // 这个方法控制整个 expedition 流程：

     // 1.检查玩家是否选择了一个 expedition。

     // 2.检查 main party 里是否有勇者。

     // 3.检查每个勇者是否有足够的基础体力开始 expedition。

     // 4.运行 5 个带选择的 expedition events。

     // 5.计算 expedition 成功或失败。

     // 6.增加金币并扣除体力。

     // 7.完成当前轮次并显示结果。

    /**
     * Starts the selected expedition and handles its result.
     * 开始选中的探险任务并处理结果。
     *
     *
     * Starts the selected expedition and handles its result.
     * The expedition flow was planned with assistance from ChatGPT
     * and then reviewed, adapted, and tested by the team.
     */
    @FXML
    private void onStartExpedition() {
        // 获取玩家在 expeditionListView 里选择的 expedition。
        Expedition selected = expeditionListView.getSelectionModel().getSelectedItem();

        // 如果玩家没有选择 expedition，就提示玩家并停止方法。
        if (selected == null) {
            messageLabel.setText("Please select an expedition.");
            return;
        }

        // 从 guild 里获取当前 main party。
        List<Adventurer> mainParty = gameEnvironment.getGuild().getMainParty();

        // 玩家 main party 里必须至少有一个勇者。
        if (mainParty.isEmpty()) {
            messageLabel.setText("You need at least one adventurer to start an expedition.");
            return;
        }

        // 获取这个 expedition 的基础 stamina 消耗。
        int baseStaminaCost = selected.getStaminaCost();


        // 检查每个勇者是否有足够的 stamina 开始 expedition。
        // 注意：
        // 这里只检查 baseStaminaCost。
        // 后面 expedition events 可能会增加 extraStaminaCost。
        for (Adventurer adventurer : mainParty) {
            if (adventurer.getStamina() < baseStaminaCost) {
                messageLabel.setText(adventurer.getName() + " does not have enough stamina.");
                return;
            }
        }

        // 运行 5 个 expedition 过程中的选择事件。
        // runExpeditionEvents() 会返回一个 int 数组：
        // eventResults[0] = 事件中额外获得的金币
        // eventResults[1] = 事件中额外消耗的 stamina
        // eventResults[2] = 如果 expedition 提前结束就是 1，否则是 0
        int[] eventResults = runExpeditionEvents();

        int extraGold = eventResults[0];
        int extraStaminaCost = eventResults[1];
        boolean endedEarly = eventResults[2] == 1;

        // 总 stamina 消耗 = expedition 基础消耗 + events 额外消耗。
        int totalStaminaCost = baseStaminaCost + extraStaminaCost;

        // 计算队伍平均 perception。
        // perception 用来判断 expedition 是否成功。
        int totalPerception = 0;

        for (Adventurer adventurer : mainParty) {
            totalPerception += adventurer.getPerception();
        }

        int averagePerception = totalPerception / mainParty.size();

        // 获取这个 expedition 需要的 requiredSkill。
        int requiredSkill = selected.getRequiredSkill();

        // 检查加上 events 额外消耗之后，
        // 是否有勇者 stamina 不够。
        boolean ranOutOfStamina = false;

        for (Adventurer adventurer : mainParty) {
            if (adventurer.getStamina() < totalStaminaCost) {
                ranOutOfStamina = true;
            }
        }

        // expedition 成功需要同时满足：
        //    平均 perception 达到要求。
        //    expedition 没有提前结束。
        //    队伍没有因为 stamina 不够而失败。
        boolean expeditionSucceeded =
                averagePerception >= requiredSkill
                        && !endedEarly
                        && !ranOutOfStamina;

        // 获取 expedition 的基础奖励金币。
        int rewardGold = selected.getRewardGold();

        // Hard 难度下 expedition reward 降低到 80%。
        if ("Hard".equals(gameEnvironment.getGuild().getDifficulty())) {
            rewardGold = rewardGold * 80 / 100;
        }

        // 玩家在 events 中拿到的 extraGold 会保留，
        // 即使最后 expedition 失败。
        int totalGoldGained = extraGold;

        // 如果 expedition 成功，再加上基础奖励 rewardGold。
        if (expeditionSucceeded) {
            totalGoldGained += rewardGold;
        }
        // 把总获得金币加入 guild。
        gameEnvironment.getGuild().addGold(totalGoldGained);

        // 给 main party 里的每个勇者扣除 stamina。
        // Adventurer.reduceStamina() 里应该已经限制 stamina 不会低于 0。
        for (Adventurer adventurer : mainParty) {
            adventurer.reduceStamina(totalStaminaCost);
        }

        gameEnvironment.completeExpedition();

        // 创建一个弹窗，显示 expedition 结果。
        Alert resultAlert = new Alert(Alert.AlertType.INFORMATION);
        resultAlert.setTitle("Expedition Result");
        resultAlert.setHeaderText(null);

        // 根据 expedition 成功或失败的原因，显示不同信息。
        if (expeditionSucceeded) {
            resultAlert.setContentText(
                    "Expedition succeeded!"
                            + "\nBase reward: " + rewardGold
                            + "\nExtra gold from events: " + extraGold
                            + "\nTotal gold gained: " + totalGoldGained
                            + "\nTotal stamina cost: " + totalStaminaCost
            );

        } else if (endedEarly) {
            resultAlert.setContentText(
                    "The expedition ended early."
                            + "\nExtra gold from events: " + extraGold
                            + "\nTotal stamina cost: " + totalStaminaCost
            );

        } else if (ranOutOfStamina) {
            resultAlert.setContentText(
                    "The party ran out of stamina during the expedition."
                            + "\nExtra gold from events: " + extraGold
                            + "\nTotal stamina cost: " + totalStaminaCost
            );

        } else {
            resultAlert.setContentText(
                    "Expedition failed. The party's perception was too low."
                            + "\nAverage perception: " + averagePerception
                            + "\nRequired perception: " + requiredSkill
                            + "\nExtra gold from events: " + extraGold
                            + "\nTotal stamina cost: " + totalStaminaCost
            );
        }

        // 显示 expedition 结果弹窗。
        resultAlert.showAndWait();

        // 获取 random event 和 salary payment 的信息。
        String eventMsg = gameEnvironment.getLastEventMessage();

        // 如果有 random event 或工资信息，就再弹出一个窗口显示。
        if (eventMsg != null && !eventMsg.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("After Expedition");
            alert.setHeaderText(null);
            alert.setContentText(eventMsg);
            alert.showAndWait();
        }

        // 如果游戏结束，打开结束页面。
        if (gameEnvironment.isGameOver()) {
            openEndScreen();

        } else {
            // 否则回到主界面，继续下一轮。
            openMainGameScreen();
        }
    }


    /**
     * Runs the choice events that happen during an expedition.
     * 运行探险过程中出现的选择事件。
     *
     * @return the result of this method
     *         本方法返回的结果
     *
     * Starts the selected expedition and handles its result.
     * The expedition flow was planned with assistance from ChatGPT
     * and then reviewed, adapted, and tested by the team.
     */
    private int[] runExpeditionEvents() { //在 expedition 过程中运行 5 个简单选择事件。
        // result[0] = extra gold gained 额外获得的金
        // result[1] = extra stamina cost 额外消耗的体力
        // result[2] = 1 if expedition ended early, otherwise 0
        // 如果 expedition 提前结束则为 1，否则为 0
        Random random = new Random();


        int extraGold = 0;
        int extraStaminaCost = 0;
        boolean endedEarly = false;

        String[] eventTexts = {
                "You find an abandoned shrine. Do you take the risky path?",
                "A wounded traveller asks for help. Do you stop to help?",
                "Bandits block the road. Do you fight them?",
                "You discover a locked treasure chest. Do you try to open it?",
                "A dark tunnel leads underground. Do you explore it?"
        };

        for (int i = 0; i < eventTexts.length; i++) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Expedition Event " + (i + 1));
            alert.setHeaderText("Event " + (i + 1));
            alert.setContentText(eventTexts[i]);

            ButtonType riskyChoice = new ButtonType("Risky Choice");
            ButtonType safeChoice = new ButtonType("Safe Choice");

            alert.getButtonTypes().setAll(riskyChoice, safeChoice);

            Optional<ButtonType> choice = alert.showAndWait();

            if (choice.isPresent() && choice.get() == riskyChoice) {
                int outcome = random.nextInt(100);

                if (outcome < 60) {
                    // 风险选择成功，获得额外金币。
                    extraGold += 15;
                } else if (outcome < 90) {
                    // 风险选择失败，消耗额外体力。
                    extraStaminaCost += 8;
                } else {
                    // 非常差的结果会提前结束 expedition。
                    endedEarly = true;
                    break;
                }

            } else {
                // 安全选择只消耗少量体力。
                extraStaminaCost += 2;
            }
        }

        int endedEarlyValue = 0;

        if (endedEarly) {
            endedEarlyValue = 1;
        }

        return new int[]{extraGold, extraStaminaCost, endedEarlyValue};
    }



    /**
     * Handles the button used to return to the main game screen.
     * 处理返回主游戏界面的按钮。
     */
    @FXML
    private void onBackToMain() { //处理返回主游戏界面的按钮。
        openMainGameScreen();
    }


    /**
     * Opens the main game screen.
     * 打开主游戏界面。
     */
    private void openMainGameScreen() { //打开主游戏界面。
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
            e.printStackTrace();
        }
    }


    /**
     * Opens the end screen.
     * 打开游戏结束界面。
     */
    private void openEndScreen() { //打开结束界面。
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/endScreen.fxml"));
            Parent root = loader.load();

            EndScreenController controller = loader.getController();
            controller.init(gameEnvironment);

            Scene scene = new Scene(root, 700, 550);
            stage.setScene(scene);
            stage.setTitle("Game Over");
        } catch (IOException e) {
            messageLabel.setText("Could not open end screen.");
            e.printStackTrace();
        }
    }
}
