package seng201.team0.models;


/**
 * Represents the item class used in the Hero Guild game.
 * 表示 Hero Guild 游戏中使用的 Item 类。
 */
public class Item {

    /**
     * The name value used by this object.
     * 这个对象使用的名字。
     */
    private String name;
    /**
     * The description used by this class.
     * 该类使用的 description 变量。
     */
    private String description;
    /**
     * The price used by this class.
     * 该类使用的 price 变量。
     */
    private int price;


    /**
     * Creates a new item object.
     * 创建一个新的 Item 对象。
     *
     * @param name the name value used to create this object
     *        创建对象时使用的 name 参数
     * @param description the description value used to create this object
     *        创建对象时使用的 description 参数
     * @param price the price value used to create this object
     *        创建对象时使用的 price 参数
     */
    public Item(String name, String description, int price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }


    /**
     * Gets the name.
     * 获取 name。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public String getName() { //获取物体名称
        return name;
    }


    /**
     * Gets the description.
     * 获取 description。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public String getDescription() {
        return description;
    }


    /**
     * Gets the price.
     * 获取 price。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public int getPrice() {
        return price;
    }

    /**
     * Returns a text description for display in the GUI.
     * 返回用于 GUI 显示的文字描述。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    @Override
    public String toString() { //返回物体名称
        return name;
    }
}
