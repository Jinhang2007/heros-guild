package seng201.team0.unittests.services;

import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;
import seng201.team0.models.Expedition;
import seng201.team0.services.GameEnvironment;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameEnvironmentTest {

    @Test
    void constructorStartsAtRoundOneAndGameIsNotOver() {
        // Arrange / Act：创建新的游戏环境
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");

        // Assert：游戏应该从第 1 轮开始，并且还没有结束
        assertEquals(1, environment.getCurrentRound());
        assertFalse(environment.isGameOver());
    }

    @Test
    void constructorCreatesInitialInventoryItems() {
        // Arrange / Act：创建新的游戏环境
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");

        // Assert：游戏开始时应该有 2 个初始物品
        assertEquals(2, environment.getGuild().getInventory().size());
    }

    @Test
    void constructorCreatesThreeHireableAdventurers() {
        // Arrange / Act：创建新的游戏环境
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");

        // Assert：guild hall 一开始应该有 3 个可招募勇者
        assertEquals(3, environment.getHireableAdventurers().size());
    }

    @Test
    void constructorCreatesThreeAvailableExpeditions() {
        // Arrange / Act：创建新的游戏环境
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");

        // Assert：每轮应该显示 3 个可选择的 expedition
        assertEquals(3, environment.getAvailableExpeditions().size());
    }

    @Test
    void availableExpeditionsAreDistinct() {
        // Arrange：创建新的游戏环境
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");
        Set<String> expeditionDescriptions = new HashSet<>();

        // Act：把 expedition 的显示文字加入 set，用来检查重复
        for (Expedition expedition : environment.getAvailableExpeditions()) {
            expeditionDescriptions.add(expedition.toString());
        }

        // Assert：3 个 expedition 应该是不同的
        assertEquals(3, expeditionDescriptions.size());
    }

    @Test
    void addStartingAdventurerAddsToMainPartyWithoutSpendingGold() {
        // Arrange：创建游戏环境和一个初始勇者
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");
        Adventurer adventurer = new Adventurer("Knight", 85, 45, 35, 10);

        // Act：加入初始勇者
        environment.addStartingAdventurer(adventurer);

        // Assert：初始勇者加入 main party，但不会扣 hiring cost
        assertTrue(environment.getGuild().getMainParty().contains(adventurer));
        assertEquals(100, environment.getGuild().getGold());
    }

    @Test
    void hireAdventurerAddsToMainPartyDeductsGoldAndRemovesFromHireableList() {
        // Arrange：选择第一个可招募勇者
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");
        Adventurer adventurer = environment.getHireableAdventurers().get(0);
        int startingGold = environment.getGuild().getGold();

        // Act：招募这个勇者
        boolean result = environment.hireAdventurer(adventurer);

        // Assert：招募成功，扣钱，加入 main party，并从 hireable list 移除
        assertTrue(result);
        assertTrue(environment.getGuild().getMainParty().contains(adventurer));
        assertFalse(environment.getHireableAdventurers().contains(adventurer));
        assertEquals(startingGold - adventurer.getHiringCost(), environment.getGuild().getGold());
    }

    @Test
    void hireAdventurerReturnsFalseWhenAdventurerIsNull() {
        // Arrange：创建新的游戏环境
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");

        // Act：尝试招募 null
        boolean result = environment.hireAdventurer(null);

        // Assert：招募失败，金币不变，main party 仍然为空
        assertFalse(result);
        assertEquals(100, environment.getGuild().getGold());
        assertEquals(0, environment.getGuild().getMainParty().size());
    }

    @Test
    void hireAdventurerReturnsFalseWhenMainPartyIsFull() {
        // Arrange：先把 main party 填满 5 个勇者
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");

        for (int i = 0; i < 5; i++) {
            environment.addStartingAdventurer(
                    new Adventurer("Starter" + i, 80, 50, 35, 10)
            );
        }

        Adventurer adventurer = environment.getHireableAdventurers().get(0);

        // Act：尝试在 main party 满员时继续招募
        boolean result = environment.hireAdventurer(adventurer);

        // Assert：招募失败，main party 仍然只有 5 人，金币没有被扣
        assertFalse(result);
        assertEquals(5, environment.getGuild().getMainParty().size());
        assertEquals(100, environment.getGuild().getGold());
    }

    @Test
    void hireAdventurerReturnsFalseWhenGuildDoesNotHaveEnoughGold() {
        // Arrange：创建 Hard 难度游戏，并花掉所有金币
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Hard");
        Adventurer adventurer = environment.getHireableAdventurers().get(0);
        environment.getGuild().spendGold(70);

        // Act：金币不足时尝试招募
        boolean result = environment.hireAdventurer(adventurer);

        // Assert：招募失败，勇者不会加入 main party
        assertFalse(result);
        assertEquals(0, environment.getGuild().getGold());
        assertFalse(environment.getGuild().getMainParty().contains(adventurer));
    }

    @Test
    void completeExpeditionIncrementsRoundAndRemainingExpeditionsChanges() {
        // Arrange：创建 5 次 expedition 的游戏
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");

        // Act：完成一次 expedition
        environment.completeExpedition();

        // Assert：当前轮数增加，已完成次数增加，剩余次数减少
        assertEquals(2, environment.getCurrentRound());
        assertEquals(1, environment.getGuild().getExpeditionsCompleted());
        assertEquals(4, environment.getRemainingExpeditions());
    }

    @Test
    void completeFinalExpeditionEndsGameWithWinMessage() {
        // Arrange：创建只需要完成 1 次 expedition 的游戏
        GameEnvironment environment = new GameEnvironment("DragonGuild", 1, "Easy");

        // Act：完成最后一次 expedition
        environment.completeExpedition();

        // Assert：游戏结束，并显示胜利信息
        assertTrue(environment.isGameOver());
        assertEquals(0, environment.getRemainingExpeditions());
        assertEquals("Win - Your guild completed all expeditions!", environment.getGameResultMessage());
    }

    @Test
    void completeExpeditionEndsGameWhenSalaryCannotBePaid() {
        // Arrange：创建工资总额远远超过金币的 main party
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Hard");

        for (int i = 0; i < 5; i++) {
            environment.addStartingAdventurer(
                    new Adventurer("Expensive" + i, 80, 50, 35, 50)
            );
        }

        // Act：完成 expedition 后需要发工资
        environment.completeExpedition();

        // Assert：工资不够支付时，游戏应该失败结束
        assertTrue(environment.isGameOver());
        assertTrue(environment.getGameResultMessage().contains("could not pay"));
    }

    @Test
    void refreshHireableAdventurersRestoresThreeOptionsAfterHiring() {
        // Arrange：先招募一个勇者，让 hireable list 变少
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");
        Adventurer adventurer = environment.getHireableAdventurers().get(0);
        environment.hireAdventurer(adventurer);

        // Act：刷新可招募勇者
        environment.refreshHireableAdventurers();

        // Assert：刷新后重新有 3 个可招募勇者
        assertEquals(3, environment.getHireableAdventurers().size());
    }

    @Test
    void initialFinalScoreEqualsStartingGold() {
        // Arrange / Act：创建 Easy 难度游戏
        GameEnvironment environment = new GameEnvironment("DragonGuild", 5, "Easy");

        // Assert：游戏刚开始时，没有完成 expedition，所以分数等于初始 gold
        assertEquals(100, environment.getFinalScore());
    }
}