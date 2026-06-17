package seng201.team0.services;

import seng201.team0.models.Adventurer;
import seng201.team0.models.Guild;
import seng201.team0.models.Item;
import seng201.team0.models.Expedition;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;

/**
 * Represents the game environment class used in the Hero Guild game.
 * 表示 Hero Guild 游戏中使用的 GameEnvironment 类。
 */
public class GameEnvironment {

    /**
     * The guild used by this class.
     * 该类使用的 guild 变量。
     */
    private final Guild guild;
    /**
     * The current round number of the game.
     * 当前游戏轮数。
     */
    private int currentRound;   // 当前是第几轮 游戏刚开始时currentRound是1
    /**
     * Whether the game has ended.
     * 游戏是否已经结束。
     */
    private boolean gameOver;   // 是否结束游戏
    /**
     * The message from the most recent random event.
     * 最近一次随机事件产生的信息。
     */
    private String lastEventMessage = ""; // 记录最近一次随机事件的描述
    /**
     * The final win or loss message for the game.
     * 游戏结束时显示的胜利或失败信息。
     */
    private String gameResultMessage = "";
    /**
     * The service object that manages market logic.
     * 负责管理市场逻辑的服务对象。
     */
    private MarketService marketService;
    /**
     * The expeditions currently available to choose.
     * 当前可以选择的探险任务列表。
     */
    private List<Expedition> availableExpeditions;//当前可选择的任务列表
    /**
     * The adventurers currently available for hire.
     * 当前可以招募的勇者列表。
     */
    private List<Adventurer> hireableAdventurers; //当前可招募的勇者列表

    /**
     * Creates a new game environment object.
     * 创建一个新的 GameEnvironment 对象。
     *
     * @param guildName the guild name value used to create this object
     *        创建对象时使用的 guildName 参数
     * @param expeditionCount the expedition count value used to create this object
     *        创建对象时使用的 expeditionCount 参数
     * @param difficulty the difficulty value used to create this object
     *        创建对象时使用的 difficulty 参数
     */
    public GameEnvironment(String guildName, int expeditionCount, String difficulty) {
        this.guild = new Guild(guildName, expeditionCount, difficulty);
        this.currentRound = 1;
        this.gameOver = false;
        this.marketService = new MarketService();
        this.availableExpeditions = new ArrayList<>();
        this.hireableAdventurers = new ArrayList<>();
        refreshAvailableExpeditions(); //随机刷新任务
        refreshHireableAdventurers();


        // 初始物品
        guild.addItem(new Item("Healing Potion", "Restores stamina.", 20));
        guild.addItem(new Item("Rookie Sword", "A basic sword for new adventurers.", 40));
    }

    // --- Getter 方法区 ---

    /**
     * Gets the guild.
     * 获取 guild。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public Guild getGuild() {
        return guild;
    }

    /**
     * Gets the market service.
     * 获取 market service。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public MarketService getMarketService() {
        return marketService;
    }

    /**
     * Checks whether game over is true.
     * 检查 game over 是否为 true。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * Gets the last event message.
     * 获取 last event message。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public String getLastEventMessage() {
        return lastEventMessage;
    }

    /**
     * Gets the current round.
     * 获取 current round。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getCurrentRound() {
        return currentRound;
    }

    /**
     * Gets the remaining expeditions.
     * 获取 remaining expeditions。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getRemainingExpeditions() {
        // 总任务 - 已完成任务 = 剩下任务
        return guild.getTotalExpeditions() - guild.getExpeditionsCompleted();
    }

    /**
     * Gets the game result message.
     * 获取 game result message。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public String getGameResultMessage() { //获取游戏结束时的结果信息。
        return gameResultMessage;
    }

    /**
     * Gets the hireable adventurers.
     * 获取 hireable adventurers。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public List<Adventurer> getHireableAdventurers() { //获取当前可以招募的勇者列表。
        return hireableAdventurers;
    }

    /**
     * Gets the available expeditions.
     * 获取 available expeditions。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public List<Expedition> getAvailableExpeditions() { //获取当前可选择的任务列表
        return availableExpeditions;
    }

    /**
     * Gets the final score.
     * 获取 final score。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getFinalScore() { //计算游戏最终分数
        //分数规则：
        //每完成一次 expedition 得 100 分
        //剩余 gold 会加入分数
        //如果完成了所有 expedition，额外加 200 分奖励。

        int score = 0;

        // 完成的 expedition 是主要分数来源。
        score += guild.getExpeditionsCompleted() * 100;

        // 剩余金币也计入分数。
        score += guild.getGold();

        // 完成全部 expedition 的奖励分。
        if (getRemainingExpeditions() <= 0) {
            score += 200;
        }

        return score;
    }

    /**
     * Refreshes the list of available expeditions.
     * 刷新当前可以选择的探险任务列表。
     */
    public void refreshAvailableExpeditions() { //刷新当前可以选择的出征任务。

        List<Expedition> expeditionPool = new ArrayList<>();

        expeditionPool.add(new Expedition("Goblin Forest", 40, 35, 10));
        expeditionPool.add(new Expedition("Cursed Ruins", 60, 55, 15));
        expeditionPool.add(new Expedition("Demon Frontier", 80, 80, 20));
        expeditionPool.add(new Expedition("Bandit Camp", 50, 45, 12));
        expeditionPool.add(new Expedition("Ancient Mine", 70, 65, 18));
        expeditionPool.add(new Expedition("Dark Swamp", 75, 70, 18));

        Collections.shuffle(expeditionPool);

        availableExpeditions.clear();

        for (int i = 0; i < 3; i++) {
            availableExpeditions.add(expeditionPool.get(i));
        }
    }

    /**
     * Refreshes the list of adventurers available for hire.
     * 刷新当前可以招募的勇者列表。
     */
    public void refreshHireableAdventurers() { //刷新当前可以招募的勇者列表
        hireableAdventurers.clear();

        hireableAdventurers.add(new Adventurer("Knight", 85, 45, 35, 10));
        hireableAdventurers.add(new Adventurer("Hunter", 70, 75, 40, 12));
        hireableAdventurers.add(new Adventurer("Wizard", 55, 90, 45, 14));
    }
    // --- 逻辑处理区 ---

    /**
     * Adds a starting adventurer without charging a hiring cost.
     * 添加初始勇者，不收取招募费用。
     *
     * @param adventurer the adventurer value used by this method
     *        本方法使用的 adventurer 参数
     */
    public void addStartingAdventurer(Adventurer adventurer) {
        guild.addAdventurer(adventurer); // 把初始勇者加入队伍
    }


    /**
     * Attempts to hire an adventurer into the main party.
     * 尝试招募一个勇者加入主队伍。
     *
     * @param adventurer the adventurer value used by this method
     *        本方法使用的 adventurer 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean hireAdventurer(Adventurer adventurer) { //尝试招募一个勇者加入主队伍
        if (adventurer == null) {
            return false;
        }

        // 主队伍最多只能有 5 个勇者。
        if (guild.getMainParty().size() >= 5) {
            return false;
        }

        // 如果公会金币足够，则支付招募费用并加入勇者。
        if (guild.spendGold(adventurer.getHiringCost())) {
            guild.addAdventurer(adventurer);
            hireableAdventurers.remove(adventurer);
            return true;
        }

        return false;
    }


    /**
     * Records the completion of an expedition and updates game state.
     * 记录一次探险完成并更新游戏状态。
     */
    public void completeExpedition() {
        if (!gameOver) {
            guild.completeExpedition();
            currentRound++;

            // 每次出征结束后，检查是否触发随机事件。
            handleRandomEvent();


            // 每次出征结束后，给所有主队伍勇者发工资。
            int totalPay = guild.getTotalPartyPay();
            boolean paid = guild.payAdventurers();

            String payMessage;

            if (paid) {
                payMessage = "【Salary】Paid adventurers " + totalPay + " gold.";
            } else {
                payMessage = "【Salary】Your guild could not pay the adventurers. Game over.";
                gameResultMessage = "Lose - Your guild could not pay the adventurers.";
                gameOver = true;
            }


            // 把工资信息接在 random event 信息后面
            if (lastEventMessage == null || lastEventMessage.isEmpty()) {
                lastEventMessage = payMessage;
            } else {
                lastEventMessage = lastEventMessage + "\n\n" + payMessage;
            }

            // 如果因为没钱发工资导致游戏结束，就直接停止后续刷新
            if (gameOver) {
                return;
            }

            if (getRemainingExpeditions() <= 0) {
                gameResultMessage = "Win - Your guild completed all expeditions!";
                gameOver = true;
            } else {
                // 每完成一次出征后刷新市场商品
                marketService.refreshMarket();

                // 每完成一次出征后刷新可选出征任务
                refreshAvailableExpeditions();

                // 每完成一次出征后刷新可招募勇者
                refreshHireableAdventurers();
            }
        }
    }


    /**
     * Handles random events after each expedition.
     * 每次 expedition 结束后，随机触发事件。
     *
     *
     * Handles random events after each expedition.
     * The random event structure was planned with assistance from ChatGPT
     * and then reviewed, adapted, and tested by the team.
     */
    private void handleRandomEvent() {
        Random rand = new Random();
        // 每次检查前先清空上一条随机事件消息。
        lastEventMessage = "";

        // 20% 概率触发随机事件。
        if (rand.nextDouble() < 0.20) {
            int eventType = rand.nextInt(6);

            if (eventType == 0) {
                // 公会获得金币。
                guild.addGold(50);
                lastEventMessage = "【Random Event】Your guild discovered a treasure chest! You received 50 gold.";

            } else if (eventType == 1) {
                // 公会失去金币。
                boolean success = guild.spendGold(30);

                if (success) {
                    lastEventMessage = "【Random Event】A thief broke into the warehouse! You lost 30 gold.";
                } else {
                    lastEventMessage = "【Random Event】A thief tried to steal gold, but your guild was too poor.";
                }

            } else if (eventType == 2) {
                // 随机一个勇者恢复 stamina。
                List<Adventurer> mainParty = guild.getMainParty();

                if (!mainParty.isEmpty()) {
                    Adventurer adventurer = mainParty.get(rand.nextInt(mainParty.size()));
                    adventurer.restoreStamina(10);

                    lastEventMessage = "【Random Event】" + adventurer.getName()
                            + " had a good rest and restored 10 stamina.";
                }

            } else if (eventType == 3) {
                // 随机一个勇者减少 stamina。
                List<Adventurer> mainParty = guild.getMainParty();

                if (!mainParty.isEmpty()) {
                    Adventurer adventurer = mainParty.get(rand.nextInt(mainParty.size()));
                    adventurer.reduceStamina(10);

                    lastEventMessage = "【Random Event】" + adventurer.getName()
                            + " was injured and lost 10 stamina.";
                }

            } else if (eventType == 4) {
                // Random adventurer learns a skill.
                // 随机一个勇者学习新技能。
                List<Adventurer> mainParty = guild.getMainParty();

                if (!mainParty.isEmpty()) {
                    Adventurer adventurer = mainParty.get(rand.nextInt(mainParty.size()));

                    String[] skills = {"Treasure Sense", "Battle Focus", "Quick Recovery"};
                    String newSkill = skills[rand.nextInt(skills.length)];

                    adventurer.learnSkill(newSkill);

                    lastEventMessage = "【Random Event】" + adventurer.getName()
                            + " learned a new skill: " + newSkill + ".";
                }
            } else {
                // Random adventurer retires from the guild.
                // 随机一个勇者从公会退休。
                List<Adventurer> mainParty = guild.getMainParty();

                if (!mainParty.isEmpty()) {
                    Adventurer adventurer = mainParty.get(rand.nextInt(mainParty.size()));

                    boolean retired = guild.retireAdventurer(adventurer);

                    if (retired) {
                        lastEventMessage = "【Random Event】" + adventurer.getName()
                                + " decided to retire from the guild.";
                    } else {
                        lastEventMessage = "【Random Event】" + adventurer.getName()
                                + " thought about retiring, but the guild still needs them.";
                    }
                }
            }
        }
    }
}
