package seng201.team0.models;

import seng201.team0.models.Item;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the guild class used in the Hero Guild game.
 * 表示 Hero Guild 游戏中使用的 Guild 类。
 */
public class Guild {

    /**
     * The name chosen for the guild.
     * 玩家选择的公会名称。
     */
    private String guildName;
    /**
     * The amount of gold currently owned by the guild.
     * 公会当前拥有的金币数量。
     */
    private int gold;
    /**
     * The total number of expeditions selected for the game.
     * 本局游戏选择的探险总次数。
     */
    private int totalExpeditions; // which is the times for a journey 冒险任务的次数
    /**
     * The number of expeditions completed so far.
     * 目前已经完成的探险次数。
     */
    private int expeditionsCompleted;
    /**
     * The selected game difficulty.
     * 玩家选择的游戏难度。
     */
    private String difficulty;
    /**
     * The main party used for upcoming expeditions.
     * 用于进行下一次探险的主队伍。
     */
    private List<Adventurer> mainParty;
    /**
     * The reserve adventurers not currently in the main party.
     * 当前不在主队伍中的后备勇者。
     */
    private List<Adventurer> reserves;
    /**
     * The list of unused items owned by the guild.
     * 公会当前拥有但尚未使用的物品列表。
     */
    private List<Item> inventory;

    /**
     * Creates a new guild object.
     * 创建一个新的 Guild 对象。
     *
     * @param guildName the guild name value used to create this object
     *        创建对象时使用的 guildName 参数
     * @param totalExpeditions the total expeditions value used to create this object
     *        创建对象时使用的 totalExpeditions 参数
     * @param difficulty the difficulty value used to create this object
     *        创建对象时使用的 difficulty 参数
     */
    public Guild(String guildName, int totalExpeditions, String difficulty) {
        this.guildName = guildName;
        this.totalExpeditions = totalExpeditions;
        this.difficulty = difficulty;
        this.expeditionsCompleted = 0;
        this.mainParty = new ArrayList<>();
        this.reserves = new ArrayList<>();
        this.inventory = new ArrayList<>();
        if ("Hard".equals(difficulty)) { // 根据玩家选择的难度设置初始金币。
            this.gold = 70;
        } else {
            this.gold = 100;
        }
    }

    /**
     * Gets the guild name.
     * 获取 guild name。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public String getGuildName() {
        return guildName;
    }

    /**
     * Gets the gold.
     * 获取 gold。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getGold() {
        return gold;
    }

    /**
     * Gets the total expeditions.
     * 获取 total expeditions。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getTotalExpeditions() {
        return totalExpeditions;
    }

    /**
     * Gets the expeditions completed.
     * 获取 expeditions completed。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getExpeditionsCompleted() {
        return expeditionsCompleted;
    }

    /**
     * Gets the difficulty.
     * 获取 difficulty。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public String getDifficulty() {
        return difficulty;
    }

    /**
     * Gets the main party.
     * 获取 main party。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public List<Adventurer> getMainParty() {
        return mainParty;
    }

    /**
     * Gets the reserves.
     * 获取 reserves。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public List<Adventurer> getReserves() { //获取 reserve 队伍里的勇者
        return reserves;
    }

    /**
     * Gets the inventory.
     * 获取 inventory。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public List<Item> getInventory() {
        return inventory;
    }

    //adventurer part
    /**
     * Adds an adventurer to the main party.
     * 将一个勇者加入主队伍。
     *
     * @param adventurer the adventurer value used by this method
     *        本方法使用的 adventurer 参数
     */
    public void addAdventurer(Adventurer adventurer) {
        mainParty.add(adventurer);
    }



    /**
     * Removes an adventurer from the guild if the guild rules allow it.
     * 在符合规则时从公会中退休一个勇者。
     *
     * @param adventurer the adventurer value used by this method
     *        本方法使用的 adventurer 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean retireAdventurer(Adventurer adventurer) { //从 guild 中退休一个勇者
        if (adventurer == null) {
            return false;
        }

        // 整个 guild 至少要保留一个勇者。
        if (mainParty.size() + reserves.size() <= 1) {
            return false;
        }

        // 不允许退休 main party 里最后一个勇者，
        // 因为 main party 必须至少保留一个人。
        if (mainParty.contains(adventurer) && mainParty.size() <= 1) {
            return false;
        }

        if (mainParty.remove(adventurer)) {
            return true;
        }

        return reserves.remove(adventurer);
    }

    /**
     * Moves an adventurer from the main party to the reserves.
     * 将勇者从主队伍移动到后备队伍。
     *
     * @param adventurer the adventurer value used by this method
     *        本方法使用的 adventurer 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean moveToReserves(Adventurer adventurer) {
        if (adventurer == null) {
            return false;
        }

        // 主队伍必须至少保留一个勇者。
        if (mainParty.size() <= 1) {
            return false;
        }

        // reserves 最多只能有 5 个勇者。
        if (reserves.size() >= 5) {
            return false;
        }

        if (mainParty.remove(adventurer)) {
            reserves.add(adventurer);
            return true;
        }

        return false;
    }

    /**
     * Moves an adventurer from the reserves back to the main party.
     * 将勇者从后备队伍移回主队伍。
     *
     * @param adventurer the adventurer value used by this method
     *        本方法使用的 adventurer 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean moveToMainParty(Adventurer adventurer) { //把勇者从 reserves 移动到 main party
        if (adventurer == null) {
            return false;
        }

        // main party 最多只能有 5 个勇者。
        if (mainParty.size() >= 5) {
            return false;
        }

        if (reserves.remove(adventurer)) {
            mainParty.add(adventurer);
            return true;
        }

        return false;
    }

    /**
     * Records the completion of an expedition and updates game state.
     * 记录一次探险完成并更新游戏状态。
     */
    public void completeExpedition() {
        expeditionsCompleted++; //记录完成一次任务 Records that one expedition has been completed.
    }

    // gold part
    /**
     * Adds gold to the guild.
     * 给公会增加金币。
     *
     * @param amount the amount value used by this method
     *        本方法使用的 amount 参数
     */
    public void addGold(int amount) {
        gold += amount; //给工会加金币 adds gold to the guild
    }

    /**
     * Attempts to spend gold from the guild.
     * 尝试从公会金币中扣除指定数量。
     *
     * @param amount the amount value used by this method
     *        本方法使用的 amount 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean spendGold(int amount) { //花费金币
        if (gold >= amount) {
            gold -= amount;
            return true;
        }
        return false;
    }

    /**
     * Gets the total party pay.
     * 获取 total party pay。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getTotalPartyPay() { //计算主队伍所有勇者一轮需要支付的工资总和
        int totalPay = 0;

        for (Adventurer adventurer : mainParty) {
            totalPay += adventurer.getPay();
        }

        return totalPay;
    }

    /**
     * Pays all adventurers in the main party if there is enough gold.
     * 在金币足够时给主队伍所有勇者发工资。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean payAdventurers() { //给主队伍所有勇者支付工资
        int totalPay = getTotalPartyPay();

        if (gold >= totalPay) { //如果金币足够支付工资，返回 true，否则返回 false
            gold -= totalPay;
            return true;
        }

        return false;
    }

    //inventory part
    /**
     * Adds an item to the guild inventory.
     * 将一个物品加入公会库存。
     *
     * @param item the item value used by this method
     *        本方法使用的 item 参数
     */
    public void addItem(Item item) {
        inventory.add(item);
    }

    /**
     * Removes an item from the guild inventory.
     * 从公会库存中移除一个物品。
     *
     * @param item the item value used by this method
     *        本方法使用的 item 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean removeItem(Item item) { //移除物品 但返回boolean 确认库存内是否有这个物品
        return inventory.remove(item);
    }

}
