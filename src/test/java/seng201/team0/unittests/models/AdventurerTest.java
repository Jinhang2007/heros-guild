package seng201.team0.unittests.models;

import org.junit.jupiter.api.Test;
import seng201.team0.models.Adventurer;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdventurerTest {

    @Test
    void reduceStaminaSubtractsCorrectAmount() {
        // Arrange：创建一个初始 stamina 为 80 的勇者
        Adventurer adventurer = new Adventurer("Knight", 80, 50, 35, 10);

        // Act：减少 30 点 stamina
        adventurer.reduceStamina(30);

        // Assert：stamina 应该变成 50
        assertEquals(50, adventurer.getStamina());
    }

    @Test
    void reduceStaminaDoesNotGoBelowZero() {
        // Arrange：创建一个 stamina 比较低的勇者
        Adventurer adventurer = new Adventurer("Hunter", 20, 70, 40, 12);

        // Act：减少超过当前 stamina 的数值
        adventurer.reduceStamina(50);

        // Assert：stamina 最低只能是 0，不能变成负数
        assertEquals(0, adventurer.getStamina());
    }

    @Test
    void restoreStaminaAddsCorrectAmount() {
        // Arrange：创建一个 stamina 为 40 的勇者
        Adventurer adventurer = new Adventurer("Wizard", 40, 90, 45, 14);

        // Act：恢复 30 点 stamina
        adventurer.restoreStamina(30);

        // Assert：stamina 应该变成 70
        assertEquals(70, adventurer.getStamina());
    }

    @Test
    void restoreStaminaDoesNotGoAboveOneHundred() {
        // Arrange：创建一个 stamina 接近满值的勇者
        Adventurer adventurer = new Adventurer("Knight", 90, 50, 35, 10);

        // Act：恢复超过上限的 stamina
        adventurer.restoreStamina(30);

        // Assert：stamina 最高只能是 100
        assertEquals(100, adventurer.getStamina());
    }

    @Test
    void increasePerceptionDoesNotGoAboveOneHundred() {
        // Arrange：创建一个 perception 接近满值的勇者
        Adventurer adventurer = new Adventurer("Hunter", 70, 95, 40, 12);

        // Act：增加超过上限的 perception
        adventurer.increasePerception(20);

        // Assert：perception 最高只能是 100
        assertEquals(100, adventurer.getPerception());
    }

    @Test
    void learnSkillChangesSkillFromNoneToNewSkill() {
        // Arrange：创建一个默认没有技能的勇者
        Adventurer adventurer = new Adventurer("Wizard", 60, 90, 45, 14);

        // Act：学习一个新技能
        adventurer.learnSkill("Treasure Sense");

        // Assert：技能应该被成功更新
        assertEquals("Treasure Sense", adventurer.getSkill());
    }
}