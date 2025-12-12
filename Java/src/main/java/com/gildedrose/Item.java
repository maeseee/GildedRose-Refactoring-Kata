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

    void updateQualityPerItem(Item item) {
        boolean agedBrie = item.name.equals("Aged Brie");
        boolean backstage = item.name.equals("Backstage passes to a TAFKAL80ETC concert");
        boolean sulfuras = item.name.equals("Sulfuras, Hand of Ragnaros");
        if (agedBrie) {
            updateAgedBrie(item);
        } else if (backstage) {
            updateBackstage(item);
        } else if (!sulfuras) {
            updateGeneralItems(item);
        }
    }

    private void updateAgedBrie(Item item) {
        increaseQuality(item);

        decreaseSellIn(item);

        if (isSellInDatePassed(item)) {
            increaseQuality(item);
        }
    }

    private void updateBackstage(Item item) {
        increaseQuality(item);
        if (item.quality < 50) {
            if (item.sellIn < 11) {
                increaseQuality(item);
            }

            if (item.sellIn < 6) {
                increaseQuality(item);
            }
        }

        decreaseSellIn(item);

        if (isSellInDatePassed(item)) {
            item.quality = 0;
        }
    }

    private void updateGeneralItems(Item item) {
        decreaseQuality(item);

        decreaseSellIn(item);

        if (isSellInDatePassed(item)) {
            decreaseQuality(item);
        }
    }

    private void increaseQuality(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }

    private void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    private boolean isSellInDatePassed(Item item) {
        return item.sellIn < 0;
    }

    @Override
    public String toString() {
        return this.name + ", " + this.sellIn + ", " + this.quality;
    }
}
