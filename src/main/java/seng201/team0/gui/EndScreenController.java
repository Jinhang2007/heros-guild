package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.services.GameEnvironment;

/**
 * Controller for the end screen.
 * EndScreen 界面的控制器。
 */
public class EndScreenController {
    /**
     * The label that displays the final gold amount.
     * 显示最终金币数量的标签。
     */
    @FXML private Label finalGoldLabel;
    /**
     * The label that displays completed and total expeditions.
     * 显示已完成和总探险次数的标签。
     */
    @FXML private Label totalExpeditionsLabel;
    /**
     * The label that displays the final game result.
     * 显示最终游戏结果的标签。
     */
    @FXML private Label resultLabel;

    /**
     * The current game environment shared by this screen.
     * 当前界面使用的游戏环境对象。
     */
    private GameEnvironment gameEnvironment;

    /**
     * Initialises this controller with the required game data.
     * 使用需要的游戏数据初始化该控制器。
     *
     * @param gameEnvironment the game environment value used by this method
     *        本方法使用的 gameEnvironment 参数
     */
    public void init(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;

        int gold = gameEnvironment.getGuild().getGold();
        int completed = gameEnvironment.getGuild().getExpeditionsCompleted();
        int total = gameEnvironment.getGuild().getTotalExpeditions();
        int score = gameEnvironment.getFinalScore();
        String guildName = gameEnvironment.getGuild().getGuildName();

        // 显示最终金币数量。
        finalGoldLabel.setText("Final Gold: " + gold);

        // 显示完成了多少次 expedition。
        totalExpeditionsLabel.setText(
                "Total number of expeditions completed: " + completed + " / " + total
        );

        // 从 GameEnvironment 获取胜利 / 失败原因。
        String gameResult = gameEnvironment.getGameResultMessage();

        // 如果没有设置结果信息，就用默认信息。
        if (gameResult == null || gameResult.isEmpty()) {
            gameResult = "Game Over.";
        }

        // 根据最终金币数量给出评价
        String evaluation;

        if (gold > 300) {
            evaluation = "Evaluation: The legendary guild!";
        } else if (gold > 100) {
            evaluation = "Evaluation: Excellent guild.";
        } else {
            evaluation = "Evaluation: Further efforts are needed.";
        }

        // 同时显示胜负结果和分数还有最终评价。
        resultLabel.setText(
                "Guild: " + guildName
                        + "\n" + gameResult
                        + "\nFinal Score: " + score
                        + "\n" + evaluation
        );
    }

    /**
     * Closes the application.
     * 关闭应用程序。
     */
    @FXML
    private void handleExit() {
        System.exit(0); // 彻底关闭程序
    }
}
