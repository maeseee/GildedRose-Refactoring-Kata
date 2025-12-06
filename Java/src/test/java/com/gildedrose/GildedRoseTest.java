package com.gildedrose;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @ParameterizedTest
    @CsvSource({
        " 1, 10, 9",
        " 0, 10, 8",
        "-1, 10, 8",
        " 1,  0, 0",
    })
    void shouldUpdateNormalItem(int sellIn, int quality, int expectedQuality) {
        String name = "MyItem";
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertItem(app.items[0], name, sellIn - 1, expectedQuality);
    }

    @ParameterizedTest
    @CsvSource({
        " 1, 10, 11",
        " 0, 10, 12",
        "-1, 10, 12",
        " 1, 50, 50",
    })
    void shouldUpdateAgedBrieItem(int sellIn, int quality, int expectedQuality) {
        String name = "Aged Brie";
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertItem(app.items[0], name, sellIn - 1, expectedQuality);
    }

    @ParameterizedTest
    @CsvSource({
        " 1, 10, 10",
        " 0, 10, 10",
        "-1, 10, 10",
    })
    void shouldUpdateSulfurasItem(int sellIn, int quality, int expectedQuality) {
        String name = "Sulfuras, Hand of Ragnaros";
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertItem(app.items[0], name, sellIn, expectedQuality);
    }

    @ParameterizedTest
    @CsvSource({
        "20, 10, 11",
        "11, 10, 11",
        "10, 10, 12",
        " 6, 10, 12",
        " 5, 10, 13",
        " 1, 10, 13",
        " 0, 10,  0"
    })
    void shouldUpdateBackstageItem(int sellIn, int quality, int expectedQuality) {
        String name = "Backstage passes to a TAFKAL80ETC concert";
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertItem(app.items[0], name, sellIn - 1, expectedQuality);
    }

    private void assertItem(Item item, String expectedName, int expectedSellIn, int expectedQuality) {
        assertEquals(expectedName, item.name);
        assertEquals(expectedSellIn, item.sellIn);
        assertEquals(expectedQuality, item.quality);
    }
}
