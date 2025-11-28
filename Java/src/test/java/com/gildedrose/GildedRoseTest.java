package com.gildedrose;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class GildedRoseTest {

    @ParameterizedTest
    @CsvSource({
        "MyItem,  1, 10,  9",
        "MyItem,  0, 10,  8",
        "MyItem, -1, 10,  8",
        "MyItem,  1,  0,  0",
    })
    void shouldUpdateAnyItemFor1Day(String name, int sellIn, int quality, int expectedQuality) {
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        updateQuality(app, 1);

        assertThat(app.items[0].name).isEqualTo(name);
        assertThat(app.items[0].sellIn).isEqualTo(sellIn - 1);
        assertThat(app.items[0].quality).isEqualTo(expectedQuality);
    }

    @ParameterizedTest
    @CsvSource({
        "Aged Brie, 1, 10, 11",
        "Aged Brie, 0, 10, 12",
        "Aged Brie, -1, 10, 12",
        "Aged Brie, 1, 50, 50"
    })
    void shouldUpdateAgedBrieItemFor1Day(String name, int sellIn, int quality, int expectedQuality) {
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        updateQuality(app, 1);

        assertThat(app.items[0].name).isEqualTo(name);
        assertThat(app.items[0].sellIn).isEqualTo(sellIn - 1);
        assertThat(app.items[0].quality).isEqualTo(expectedQuality);
    }

    @ParameterizedTest
    @CsvSource({
        "'Sulfuras, Hand of Ragnaros',  1, 10",
        "'Sulfuras, Hand of Ragnaros',  0, 10",
        "'Sulfuras, Hand of Ragnaros', -1, 10"
    })
    void shouldUpdateSulfurasItemFor1Day(String name, int sellIn, int quality) {
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        updateQuality(app, 1);

        assertThat(app.items[0].name).isEqualTo(name);
        assertThat(app.items[0].sellIn).isEqualTo(sellIn);
        assertThat(app.items[0].quality).isEqualTo(quality);
    }

    @ParameterizedTest
    @CsvSource({
        "'Backstage passes to a TAFKAL80ETC concert', 20, 10, 11",
        "'Backstage passes to a TAFKAL80ETC concert', 11, 10, 11",
        "'Backstage passes to a TAFKAL80ETC concert', 10, 10, 12",
        "'Backstage passes to a TAFKAL80ETC concert',  6, 10, 12",
        "'Backstage passes to a TAFKAL80ETC concert',  5, 10, 13",
        "'Backstage passes to a TAFKAL80ETC concert',  1, 10, 13",
        "'Backstage passes to a TAFKAL80ETC concert',  0, 10,  0"
    })
    void shouldUpdateBackstageItemFor1Day(String name, int sellIn, int quality, int expectedQuality) {
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        updateQuality(app, 1);

        assertThat(app.items[0].name).isEqualTo(name);
        assertThat(app.items[0].sellIn).isEqualTo(sellIn - 1);
        assertThat(app.items[0].quality).isEqualTo(expectedQuality);
    }

    private void updateQuality(GildedRose app, int days) {
        for (int i = 0; i < days; i++) {
            app.updateQuality();
        }
    }

}
