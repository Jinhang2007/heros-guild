package seng201.team0.services;

import seng201.team0.models.Item;
import seng201.team0.models.Guild;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class that manages market logic.
 * 负责管理 Market 相关逻辑的服务类。
 */
public class MarketService {

    private List<Item> currentItems = new ArrayList<>();

    /**
     * Creates a new market service object.
     * 创建一个新的 MarketService 对象。
     */
    public MarketService() {
        // Create the market service and add starting items.
        // 创建市场服务，并加入初始商品。
        currentItems.add(new Item("Healing Potion", "Restores stamina.", 20));
        currentItems.add(new Item("Iron Sword", "A stronger sword for adventurers.", 40));
        currentItems.add(new Item("Magic Tome", "Improves magical ability.", 50));
    }

    /**
     * Attempts to purchase an item from the market.
     * 尝试从市场购买一个物品。
     *
     * @param guild the guild value used by this method
     *        本方法使用的 guild 参数
     * @param item the item value used by this method
     *        本方法使用的 item 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean purchaseItem(Guild guild, Item item) {
        // 如果没有选择物品，则不能购买。
        if (item == null) {
            return false;
        }

        // 如果该物品不在当前市场中，则不能购买。
        if (!currentItems.contains(item)) {
            return false;
        }

        // 如果公会金币足够，则扣除金币并把物品加入库存。
        if (guild.spendGold(item.getPrice())) {
            guild.addItem(item);
            currentItems.remove(item);
            return true;
        }

        return false;
    }

    /**
     * Attempts to sell an item from the guild inventory.
     * 尝试从公会库存中卖出一个物品。
     *
     * @param guild the guild value used by this method
     *        本方法使用的 guild 参数
     * @param item the item value used by this method
     *        本方法使用的 item 参数
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public boolean sellItem(Guild guild, Item item) { //从公会 inventory 中卖出一个物品。
        if (item == null) { //没选 item → 不能卖
            return false;
        }

        if (!guild.getInventory().contains(item)) {//inventory 里没有这个 item → 不能卖
            return false;
        }

        int sellPrice = item.getPrice() / 2;   //能卖 → 获得原价一半 gold

        guild.addGold(sellPrice);
        guild.removeItem(item);    //然后从 inventory 删除这个 item

        return true;

    }


    /**
     * Refreshes the items currently available in the market.
     * 刷新当前市场中的商品。
     */
    public void refreshMarket() { //刷新市场中的商品。
        currentItems.clear();

        currentItems.add(new Item("Healing Potion", "Restores stamina.", 20));
        currentItems.add(new Item("Iron Sword", "Better than wood.", 50));
        currentItems.add(new Item("Magic Wand", "For mages.", 60));
    }

    /**
     * Gets the current items.
     * 获取 current items。
     *
     * @return the result of this method
     *         本方法返回的结果
     */
    public List<Item> getCurrentItems() {
        return currentItems;
    }
}