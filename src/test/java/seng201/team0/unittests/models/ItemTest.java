package seng201.team0.unittests.models;

import org.junit.jupiter.api.Test;
import seng201.team0.models.Item;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ItemTest {

    @Test
    void constructorStoresItemDetailsCorrectly() {
        // Arrange / Act：创建一个 item
        Item item = new Item("Healing Potion", "Restores stamina.", 20);

        // Assert：item 的基本信息应该被正确保存
        assertEquals("Healing Potion", item.getName());
        assertEquals("Restores stamina.", item.getDescription());
        assertEquals(20, item.getPrice());
    }

    @Test
    void toStringReturnsItemName() {
        // Arrange：创建一个 item
        Item item = new Item("Magic Tome", "Improves magical ability.", 50);

        // Act：获取 item 的显示文字
        String result = item.toString();

        // Assert：ListView 里应该显示 item 名字
        assertEquals("Magic Tome", result);
    }

    @Test
    void itemCanStoreZeroPrice() {
        // Arrange / Act：创建一个免费 item
        Item item = new Item("Free Gift", "A free market reward.", 0);

        // Assert：price 可以是 0
        assertEquals(0, item.getPrice());
    }

    @Test
    void itemCanStoreLongDescription() {
        // Arrange：准备一个较长的描述
        String description = "A rare magical item that can help adventurers during difficult expeditions.";

        // Act：创建 item
        Item item = new Item("Rare Charm", description, 80);

        // Assert：description 应该完整保存
        assertEquals(description, item.getDescription());
    }
}