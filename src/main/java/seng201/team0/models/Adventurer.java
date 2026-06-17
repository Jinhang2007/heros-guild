package seng201.team0.models;

/**
 * Represents the adventurer class used in the Hero Guild game.
 * 表示 Hero Guild 游戏中使用的 Adventurer 类。
 */
public class Adventurer {
    /**
     * The name value used by this object.
     * 这个对象使用的名字。
     */
    private String name;
    /**
     * The current stamina value.
     * 当前体力值。
     */
    private int stamina;
    /**
     * The current perception value.
     * 当前感知能力数值。
     */
    private int perception;
    /**
     * The amount of gold required to hire the adventurer.
     * 招募勇者所需要的金币数量。
     */
    private int hiringCost;
    /**
     * The amount of gold paid after each expedition.
     * 每次探险后需要支付的工资。
     */
    private int pay;
    /**
     * The skill currently learned by the adventurer.
     * 勇者当前学会的技能。
     */
    private String skill;

    /**
     * Creates a new adventurer object.
     * 创建一个新的 Adventurer 对象。
     *
     * @param name the name value used to create this object
     *        创建对象时使用的 name 参数
     * @param stamina the stamina value used to create this object
     *        创建对象时使用的 stamina 参数
     * @param perception the perception value used to create this object
     *        创建对象时使用的 perception 参数
     * @param hiringCost the hiring cost value used to create this object
     *        创建对象时使用的 hiringCost 参数
     * @param pay the pay value used to create this object
     *        创建对象时使用的 pay 参数
     */
    public Adventurer(String name, int stamina, int perception, int hiringCost, int pay) {
        this.name = name;
        this.stamina = stamina;
        this.perception = perception;
        this.hiringCost = hiringCost;
        this.pay = pay;
        this.skill = "None";
    }

    /**
     * Gets the name.
     * 获取 name。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the stamina.
     * 获取 stamina。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getStamina() {
        return stamina;
    }

    /**
     * Gets the perception.
     * 获取 perception。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getPerception() {
        return perception;
    }

    /**
     * Gets the hiring cost.
     * 获取 hiring cost。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getHiringCost() {
        return hiringCost;
    }

    /**
     * Gets the pay.
     * 获取 pay。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getPay() {
        return pay;
    }

    /**
     * Gets the skill.
     * 获取 skill。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public String getSkill() {
        return skill;
    }

    /**
     * Gives the adventurer a new skill.
     * 让勇者学习一个新的技能。
     *
     * @param skill the skill value used by this method
     *        本方法使用的 skill 参数
     */
    public void learnSkill(String skill) {
        this.skill = skill;
    }

    /**
     * Reduces the adventurer's stamina without going below zero.
     * 减少勇者体力，并保证不会低于 0。
     *
     * @param amount the amount value used by this method
     *        本方法使用的 amount 参数
     */
    public void reduceStamina(int amount) { //减少勇者体力 但不会小于0 最低=0
        stamina -= amount;

        if (stamina < 0) {
            stamina = 0;
        }
    }

    /**
     * Restores the adventurer's stamina without going above 100.
     * 恢复勇者体力，并保证不会超过 100。
     *
     * @param amount the amount value used by this method
     *        本方法使用的 amount 参数
     */
    public void restoreStamina(int amount) { //恢复勇者的体力，体力不会超过 100。
        stamina += amount;

        if (stamina > 100) {
            stamina = 100;
        }
    }

    /**
     * Increases the adventurer's perception without going above 100.
     * 提高勇者感知能力，并保证不会超过 100。
     *
     * @param amount the amount value used by this method
     *        本方法使用的 amount 参数
     */
    public void increasePerception(int amount) { //提高勇者的 perception
        perception += amount;

        if (perception > 100) {
            perception = 100;
        }
    }

    /**
     * Returns a text description for display in the GUI.
     * 返回用于 GUI 显示的文字描述。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    @Override
    public String toString() {
        return name
                + " | Stamina: " + stamina
                + " | Perception: " + perception
                + " | Skill: " + skill;
    }
}

