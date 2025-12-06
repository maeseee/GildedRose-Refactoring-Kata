package com.gildedrose;

public class Item {

    public String name;

    public int sellIn;

    public int quality;

    public Item(String name, int sellIn, int quality) {
        this.name = name;
        this.sellIn = sellIn;
        this.quality = quality;
    }

    @Override
    public String toString() {
        return this.name + ", " + this.sellIn + ", " + this.quality;
    }

    void updateItem() {
        boolean agedBrie = name.equals("Aged Brie");
        boolean backstage = name.equals("Backstage passes to a TAFKAL80ETC concert");
        boolean sulfuras = name.equals("Sulfuras, Hand of Ragnaros");
        if (agedBrie) {
            updateAgedBrie();
        } else if (backstage) {
            updateBackstage();
        } else if (sulfuras) {
            // do nothing
        } else {
            updateOthers();
        }
    }

    private void updateOthers() {
        if (quality > 0) {
            quality = quality - 1;
        }

        sellIn = sellIn - 1;

        if (sellIn < 0) {
            if (quality > 0) {
                quality = quality - 1;
            }
        }
    }

    private void updateBackstage() {
        if (quality < 50) {
            increaseQuality();

            if (sellIn < 11) {
                increaseQualityIfLowerThanMax();
            }

            if (sellIn < 6) {
                increaseQualityIfLowerThanMax();
            }
        }

        sellIn = sellIn - 1;

        if (sellIn < 0) {
            quality = 0;
        }
    }

    private void increaseQualityIfLowerThanMax() {
        if (quality < 50) {
            increaseQuality();
        }
    }

    private void updateAgedBrie() {
        increaseQualityIfLowerThanMax();

        sellIn = sellIn - 1;

        if (sellIn < 0) {
            increaseQualityIfLowerThanMax();
        }
    }

    private void increaseQuality() {
        quality = quality + 1;
    }
}
