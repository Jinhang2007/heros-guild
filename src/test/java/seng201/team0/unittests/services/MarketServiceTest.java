package seng201.team0.unittests.services;

import org.junit.jupiter.api.Test;
import seng201.team0.models.Guild;
import seng201.team0.models.Item;
import seng201.team0.services.MarketService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MarketServiceTest {

    @Test
    void constructorCreatesThreeStartingMarketItems() {
        // Arrange / Act：创建一个新的 market service
        MarketService marketService = new MarketService();

        // Assert：市场一开始应该有 3 个商品
        assertEquals(3, marketService.getCurrentItems().size());
    }

    @Test
    void purchaseItemAddsItemToInventoryAndDeductsGold() {
        // Arrange：创建 guild 和 market，并选择市场里的第一个商品
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();
        Item item = marketService.getCurrentItems().get(0);
        int startingGold = guild.getGold();

        // Act：购买这个商品
        boolean result = marketService.purchaseItem(guild, item);

        // Assert：购买成功，商品进入 inventory，金币减少对应价格
        assertTrue(result);
        assertTrue(guild.getInventory().contains(item));
        assertEquals(startingGold - item.getPrice(), guild.getGold());
    }

    @Test
    void purchaseItemRemovesItemFromMarketAfterSuccessfulPurchase() {
        // Arrange：选择市场里的一个商品
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();
        Item item = marketService.getCurrentItems().get(0);

        // Act：购买这个商品
        boolean result = marketService.purchaseItem(guild, item);

        // Assert：购买成功后，商品应该从市场列表中移除
        assertTrue(result);
        assertFalse(marketService.getCurrentItems().contains(item));
    }

    @Test
    void purchaseItemReturnsFalseWhenItemIsNull() {
        // Arrange：创建 guild 和 market
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();

        // Act：尝试购买 null
        boolean result = marketService.purchaseItem(guild, null);

        // Assert：购买失败，金币和库存都不应该改变
        assertFalse(result);
        assertEquals(100, guild.getGold());
        assertEquals(0, guild.getInventory().size());
    }

    @Test
    void purchaseItemReturnsFalseWhenItemIsNotInMarket() {
        // Arrange：创建一个不在市场列表里的商品
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();
        Item outsideItem = new Item("Outside Item", "This item is not sold here.", 20);

        // Act：尝试购买不在市场里的商品
        boolean result = marketService.purchaseItem(guild, outsideItem);

        // Assert：购买失败，guild 不应该获得这个商品
        assertFalse(result);
        assertFalse(guild.getInventory().contains(outsideItem));
        assertEquals(100, guild.getGold());
    }

    @Test
    void purchaseItemReturnsFalseWhenGuildDoesNotHaveEnoughGold() {
        // Arrange：先让 guild 花掉大部分金币，再尝试买贵的商品
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();
        Item expensiveItem = marketService.getCurrentItems().get(2);
        guild.spendGold(70);

        // Act：只剩 30 gold，无法购买 50 gold 的商品
        boolean result = marketService.purchaseItem(guild, expensiveItem);

        // Assert：购买失败，金币不变，商品仍然留在市场
        assertFalse(result);
        assertEquals(30, guild.getGold());
        assertFalse(guild.getInventory().contains(expensiveItem));
        assertTrue(marketService.getCurrentItems().contains(expensiveItem));
    }

    @Test
    void sellItemAddsHalfPriceGoldAndRemovesItemFromInventory() {
        // Arrange：把一个商品加入 guild inventory
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();
        Item item = new Item("Iron Sword", "A stronger sword.", 40);
        guild.addItem(item);

        // Act：卖出这个商品
        boolean result = marketService.sellItem(guild, item);

        // Assert：卖出成功，获得半价金币，商品从 inventory 移除
        assertTrue(result);
        assertEquals(120, guild.getGold());
        assertFalse(guild.getInventory().contains(item));
    }

    @Test
    void sellItemReturnsFalseWhenItemIsNull() {
        // Arrange：创建 guild 和 market
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();

        // Act：尝试卖出 null
        boolean result = marketService.sellItem(guild, null);

        // Assert：卖出失败，金币不改变
        assertFalse(result);
        assertEquals(100, guild.getGold());
    }

    @Test
    void sellItemReturnsFalseWhenItemIsNotInInventory() {
        // Arrange：创建一个不在 inventory 里的商品
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();
        Item outsideItem = new Item("Outside Item", "Not owned by the guild.", 40);

        // Act：尝试卖出没有拥有的商品
        boolean result = marketService.sellItem(guild, outsideItem);

        // Assert：卖出失败，金币不改变
        assertFalse(result);
        assertEquals(100, guild.getGold());
    }

    @Test
    void refreshMarketReplacesCurrentItemsWithThreeNewItems() {
        // Arrange：先购买一个商品，让市场只剩 2 个商品
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        MarketService marketService = new MarketService();
        Item boughtItem = marketService.getCurrentItems().get(0);
        marketService.purchaseItem(guild, boughtItem);

        // Act：刷新市场
        marketService.refreshMarket();

        // Assert：刷新后市场应该重新有 3 个商品
        assertEquals(3, marketService.getCurrentItems().size());
    }
}