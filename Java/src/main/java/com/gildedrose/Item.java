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
        boolean sulfas = name.equals("Sulfuras, Hand of Ragnaros");
        if (!agedBrie && !backstage) {
            if (quality > 0) {
                if (!sulfas) {
                    decreaseQuality();
                }
            }
        } else {
            increaseQualityWithUpperLimit();

            if (backstage) {
                if (sellIn < 11) {
                    increaseQualityWithUpperLimit();
                }

                if (sellIn < 6) {
                    increaseQualityWithUpperLimit();
                }

            }
        }

        if (!sulfas) {
            sellIn = sellIn - 1;
        }

        if (sellIn < 0) {
            if (!agedBrie) {
                if (!backstage) {
                    if (quality > 0) {
                        if (!sulfas) {
                            decreaseQuality();
                        }
                    }
                } else {
                    quality = 0;
                }
            } else {
                increaseQualityWithUpperLimit();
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
