package seng201.team0.unittests.models;

import org.junit.jupiter.api.Test;
import seng201.team0.models.Expedition;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpeditionTest {

    @Test
    void constructorStoresExpeditionDetailsCorrectly() {
        // Arrange / Act：创建一个 expedition
        Expedition expedition = new Expedition("Goblin Forest", 40, 35, 10);

        // Assert：expedition 的数值应该被正确保存
        assertEquals(40, expedition.getRequiredSkill());
        assertEquals(35, expedition.getRewardGold());
        assertEquals(10, expedition.getStaminaCost());
    }

    @Test
    void toStringIncludesExpeditionNameRequiredSkillAndReward() {
        // Arrange：创建一个 expedition
        Expedition expedition = new Expedition("Cursed Ruins", 60, 55, 15);

        // Act：获取 expedition 的显示文字
        String result = expedition.toString();

        // Assert：显示文字应该包含名字、要求和奖励，方便玩家选择
        assertTrue(result.contains("Cursed Ruins"));
        assertTrue(result.contains("Req: 60"));
        assertTrue(result.contains("Reward: $55"));
    }

    @Test
    void toStringUsesExpectedFormat() {
        // Arrange：创建一个 expedition
        Expedition expedition = new Expedition("Demon Frontier", 80, 80, 20);

        // Act：获取 expedition 的完整显示文字
        String result = expedition.toString();

        // Assert：格式应该和 GUI ListView 里显示的一致
        assertEquals("Demon Frontier (Req: 80, Reward: $80)", result);
    }

    @Test
    void expeditionCanStoreHighDifficultyValues() {
        // Arrange / Act：创建一个高难度 expedition
        Expedition expedition = new Expedition("Ancient Mine", 100, 120, 30);

        // Assert：高难度 expedition 的数据也应该正确保存
        assertEquals(100, expedition.getRequiredSkill());
        assertEquals(120, expedition.getRewardGold());
        assertEquals(30, expedition.getStaminaCost());
    }
}