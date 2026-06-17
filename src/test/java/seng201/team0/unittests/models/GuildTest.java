package seng201.team0.unittests.models;

import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Guild;
import seng201.team0.models.Item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GuildTest {

    @Test
    void constructorGivesEasyGuildOneHundredGold() {
        // Arrange / Act：创建 Easy 难度的 guild
        Guild guild = new Guild("DragonGuild", 5, "Easy");

        // Assert：Easy 难度初始金币应该是 100
        assertEquals(100, guild.getGold());
    }

    @Test
    void constructorGivesHardGuildSeventyGold() {
        // Arrange / Act：创建 Hard 难度的 guild
        Guild guild = new Guild("DragonGuild", 5, "Hard");

        // Assert：Hard 难度初始金币应该是 70
        assertEquals(70, guild.getGold());
    }

    @Test
    void spendGoldReturnsTrueAndDeductsGoldWhenEnoughGold() {
        // Arrange：创建一个有 100 gold 的 guild
        Guild guild = new Guild("DragonGuild", 5, "Easy");

        // Act：花费 40 gold
        boolean result = guild.spendGold(40);

        // Assert：花费成功，并且剩余 60 gold
        assertTrue(result);
        assertEquals(60, guild.getGold());
    }

    @Test
    void spendGoldReturnsFalseAndKeepsGoldWhenNotEnoughGold() {
        // Arrange：创建一个只有 70 gold 的 Hard guild
        Guild guild = new Guild("DragonGuild", 5, "Hard");

        // Act：尝试花费超过当前拥有的 gold
        boolean result = guild.spendGold(100);

        // Assert：花费失败，gold 不应该改变
        assertFalse(result);
        assertEquals(70, guild.getGold());
    }

    @Test
    void payAdventurersDeductsTotalPartyPayWhenEnoughGold() {
        // Arrange：创建两个需要发工资的勇者
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        guild.addAdventurer(new Adventurer("Knight", 80, 50, 35, 10));
        guild.addAdventurer(new Adventurer("Hunter", 70, 75, 40, 12));

        // Act：给 main party 的勇者发工资
        boolean result = guild.payAdventurers();

        // Assert：总工资是 22，所以 gold 从 100 变成 78
        assertTrue(result);
        assertEquals(78, guild.getGold());
    }

    @Test
    void payAdventurersReturnsFalseAndKeepsGoldWhenNotEnoughGold() {
        // Arrange：创建工资总额超过 guild gold 的情况
        Guild guild = new Guild("DragonGuild", 5, "Hard");
        guild.addAdventurer(new Adventurer("Knight", 80, 50, 35, 50));
        guild.addAdventurer(new Adventurer("Wizard", 60, 90, 45, 40));

        // Act：尝试支付 90 gold 工资，但 Hard guild 只有 70 gold
        boolean result = guild.payAdventurers();

        // Assert：支付失败，gold 保持不变
        assertFalse(result);
        assertEquals(70, guild.getGold());
    }

    @Test
    void moveToReservesMovesAdventurerFromMainParty() {
        // Arrange：main party 至少有两个勇者，这样可以移动一个到 reserve
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        Adventurer knight = new Adventurer("Knight", 80, 50, 35, 10);
        Adventurer hunter = new Adventurer("Hunter", 70, 75, 40, 12);
        guild.addAdventurer(knight);
        guild.addAdventurer(hunter);

        // Act：把 Hunter 移动到 reserves
        boolean result = guild.moveToReserves(hunter);

        // Assert：Hunter 应该离开 main party，并加入 reserves
        assertTrue(result);
        assertFalse(guild.getMainParty().contains(hunter));
        assertTrue(guild.getReserves().contains(hunter));
    }

    @Test
    void moveToReservesDoesNotMoveLastMainPartyAdventurer() {
        // Arrange：main party 只有一个勇者
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        Adventurer knight = new Adventurer("Knight", 80, 50, 35, 10);
        guild.addAdventurer(knight);

        // Act：尝试把最后一个 main party 勇者移到 reserves
        boolean result = guild.moveToReserves(knight);

        // Assert：main party 必须至少保留一个勇者，所以移动失败
        assertFalse(result);
        assertTrue(guild.getMainParty().contains(knight));
        assertFalse(guild.getReserves().contains(knight));
    }

    @Test
    void moveToMainPartyMovesAdventurerFromReserves() {
        // Arrange：先把一个勇者移动到 reserves
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        Adventurer knight = new Adventurer("Knight", 80, 50, 35, 10);
        Adventurer hunter = new Adventurer("Hunter", 70, 75, 40, 12);
        guild.addAdventurer(knight);
        guild.addAdventurer(hunter);
        guild.moveToReserves(hunter);

        // Act：再把 Hunter 从 reserves 移回 main party
        boolean result = guild.moveToMainParty(hunter);

        // Assert：Hunter 应该回到 main party，并离开 reserves
        assertTrue(result);
        assertTrue(guild.getMainParty().contains(hunter));
        assertFalse(guild.getReserves().contains(hunter));
    }

    @Test
    void moveToMainPartyReturnsFalseWhenMainPartyIsFull() {
        // Arrange：main party 已经有 5 个勇者
        Guild guild = new Guild("DragonGuild", 5, "Easy");

        for (int i = 0; i < 5; i++) {
            guild.addAdventurer(new Adventurer("Adventurer" + i, 80, 50, 35, 10));
        }

        Adventurer reserveAdventurer = new Adventurer("Reserve", 70, 70, 40, 12);
        guild.getReserves().add(reserveAdventurer);

        // Act：尝试把 reserve 勇者移入已经满员的 main party
        boolean result = guild.moveToMainParty(reserveAdventurer);

        // Assert：main party 最多 5 人，所以移动失败
        assertFalse(result);
        assertEquals(5, guild.getMainParty().size());
        assertTrue(guild.getReserves().contains(reserveAdventurer));
    }

    @Test
    void retireAdventurerReturnsFalseWhenOnlyOneAdventurerExists() {
        // Arrange：整个 guild 只有一个勇者
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        Adventurer knight = new Adventurer("Knight", 80, 50, 35, 10);
        guild.addAdventurer(knight);

        // Act：尝试退休唯一的勇者
        boolean result = guild.retireAdventurer(knight);

        // Assert：guild 至少要保留一个勇者，所以退休失败
        assertFalse(result);
        assertTrue(guild.getMainParty().contains(knight));
    }

    @Test
    void retireAdventurerRemovesAdventurerWhenMoreThanOneExists() {
        // Arrange：guild 有两个勇者
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        Adventurer knight = new Adventurer("Knight", 80, 50, 35, 10);
        Adventurer hunter = new Adventurer("Hunter", 70, 75, 40, 12);
        guild.addAdventurer(knight);
        guild.addAdventurer(hunter);

        // Act：退休其中一个勇者
        boolean result = guild.retireAdventurer(hunter);

        // Assert：退休成功，该勇者从 guild 中移除
        assertTrue(result);
        assertFalse(guild.getMainParty().contains(hunter));
    }

    @Test
    void removeItemReturnsTrueAndRemovesItemWhenItemExists() {
        // Arrange：把一个 item 加入 inventory
        Guild guild = new Guild("DragonGuild", 5, "Easy");
        Item potion = new Item("Healing Potion", "Restores stamina.", 20);
        guild.addItem(potion);

        // Act：从 inventory 移除这个 item
        boolean result = guild.removeItem(potion);

        // Assert：移除成功，并且 inventory 不再包含这个 item
        assertTrue(result);
        assertFalse(guild.getInventory().contains(potion));
    }
}