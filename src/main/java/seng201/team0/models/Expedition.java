package seng201.team0.models;

/**
 * Represents the expedition class used in the Hero Guild game.
 * 表示 Hero Guild 游戏中使用的 Expedition 类。
 */
public class Expedition {
    /**
     * The name value used by this object.
     * 这个对象使用的名字。
     */
    private String name;
    /**
     * The required perception value for this expedition.
     * 完成该探险所需要的感知能力数值。
     */
    private int requiredSkill; // 要求的技能点/战斗力
    /**
     * The amount of gold rewarded by this expedition.
     * 完成该探险可获得的金币奖励。
     */
    private int rewardGold;    // 奖励金币
    /**
     * The stamina cost of this expedition.
     * 进行该探险所需要消耗的体力。
     */
    private int staminaCost;   // 消耗的体力

    /**
     * Creates a new expedition object.
     * 创建一个新的 Expedition 对象。
     *
     * @param name the name value used to create this object
     *        创建对象时使用的 name 参数
     * @param requiredSkill the required skill value used to create this object
     *        创建对象时使用的 requiredSkill 参数
     * @param rewardGold the reward gold value used to create this object
     *        创建对象时使用的 rewardGold 参数
     * @param staminaCost the stamina cost value used to create this object
     *        创建对象时使用的 staminaCost 参数
     */
    public Expedition(String name, int requiredSkill, int rewardGold, int staminaCost) {
        this.name = name;
        this.requiredSkill = requiredSkill;
        this.rewardGold = rewardGold;
        this.staminaCost = staminaCost;
    }

    // Getter 方法 (用于逻辑计算和 UI 显示)
    /**
     * Gets the required skill.
     * 获取 required skill。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getRequiredSkill() { return requiredSkill; }
    /**
     * Gets the reward gold.
     * 获取 reward gold。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getRewardGold() { return rewardGold; }
    /**
     * Gets the stamina cost.
     * 获取 stamina cost。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getStaminaCost() { return staminaCost; }

    /**
     * Returns a text description for display in the GUI.
     * 返回用于 GUI 显示的文字描述。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    @Override
    public String toString() {
        return name + " (Req: " + requiredSkill + ", Reward: $" + rewardGold + ")";
    }
}
