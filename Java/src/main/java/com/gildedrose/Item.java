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

    void updateQualityOnItem() {
        boolean agedBrie = name.equals("Aged Brie");
        boolean backstage = name.equals("Backstage passes to a TAFKAL80ETC concert");
        boolean sulfuras = name.equals("Sulfuras, Hand of Ragnaros");

        if (agedBrie) {
            handleAgedBrie();
        } else if (backstage) {
            handleBackstage();
        } else if (!sulfuras) {
            handleOtherItems();
        }
    }

    private void handleAgedBrie() {
        increaseQualityWithUpperLimit();
        decreaseSellIn();
        if (sellIn < 0) {
            increaseQualityWithUpperLimit();
        }
    }

    private void handleBackstage() {
        increaseQualityWithUpperLimit();
        if (sellIn < 11) {
            increaseQualityWithUpperLimit();
        }
        if (sellIn < 6) {
            increaseQualityWithUpperLimit();
        }
        decreaseSellIn();

        if (sellIn < 0) {
            quality = 0;
        }
    }

    private void decreaseSellIn() {
        sellIn = sellIn - 1;
    }

    private void handleOtherItems() {
        if (quality > 0) {
            decreaseQuality();
        }

        decreaseSellIn();

        if (sellIn < 0) {
            if (quality > 0) {
                decreaseQuality();
            }
        }
    }

    private void increaseQualityWithUpperLimit() {
        if (quality < 50) {
            quality = quality + 1;
        }
    }

    private void decreaseQuality() {
        quality = quality - 1;
    }

    @Override
    public String toString() {
        return this.name + ", " + this.sellIn + ", " + this.quality;
    }
}
