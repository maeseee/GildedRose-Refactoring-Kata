package com.gildedrose;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class GildedRoseTest {

    @ParameterizedTest
    @CsvSource({
        " 1, 10,  9",
        " 0, 10,  8",
        "-1, 10,  8",
        " 1,  0,  0",
    })
    void shouldUpdateAnyItemFor1Day(int sellIn, int quality, int expectedQuality) {
        String name = "MyItem";
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertThat(app.items[0].name).isEqualTo(name);
        assertThat(app.items[0].sellIn).isEqualTo(sellIn - 1);
        assertThat(app.items[0].quality).isEqualTo(expectedQuality);
    }

    @ParameterizedTest
    @CsvSource({
        " 1, 10, 11",
        " 0, 10, 12",
        "-1, 10, 12",
        " 1, 50, 50"
    })
    void shouldUpdateAgedBrieItemFor1Day(int sellIn, int quality, int expectedQuality) {
        String name = "Aged Brie";
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertThat(app.items[0].name).isEqualTo(name);
        assertThat(app.items[0].sellIn).isEqualTo(sellIn - 1);
        assertThat(app.items[0].quality).isEqualTo(expectedQuality);
    }

    @ParameterizedTest
    @CsvSource({
        " 1, 10",
        " 0, 10",
        "-1, 10"
    })
    void shouldUpdateSulfurasItemFor1Day(int sellIn, int quality) {
        String name = "Sulfuras, Hand of Ragnaros";
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertThat(app.items[0].name).isEqualTo(name);
        assertThat(app.items[0].sellIn).isEqualTo(sellIn);
        assertThat(app.items[0].quality).isEqualTo(quality);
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
    void shouldUpdateBackstageItemFor1Day(int sellIn, int quality, int expectedQuality) {
        String name = "Backstage passes to a TAFKAL80ETC concert";
        Item[] items = new Item[]{new Item(name, sellIn, quality)};
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertThat(app.items[0].name).isEqualTo(name);
        assertThat(app.items[0].sellIn).isEqualTo(sellIn - 1);
        assertThat(app.items[0].quality).isEqualTo(expectedQuality);
    }

}
