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
        decreaseQuality();

        decreaseSellIn();

        if (sellIn < 0) {
            decreaseQuality();
        }
    }

    private void decreaseQuality() {
        if (quality > 0) {
            quality = quality - 1;
        }
    }

    private void decreaseSellIn() {
        sellIn = sellIn - 1;
    }

    private void updateBackstage() {
        increaseQuality();
        if (quality < 50) {

            if (sellIn < 11) {
                increaseQuality();
            }

            if (sellIn < 6) {
                increaseQuality();
            }
        }

        decreaseSellIn();

        if (sellIn < 0) {
            quality = 0;
        }
    }

    private void increaseQuality() {
        if (quality < 50) {
            quality = quality + 1;
        }
    }

    private void updateAgedBrie() {
        increaseQuality();

        decreaseSellIn();

        if (sellIn < 0) {
            increaseQuality();
        }
    }

}
