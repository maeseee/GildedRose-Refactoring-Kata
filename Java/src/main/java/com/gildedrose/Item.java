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
        } else if (sulfuras) {
            if (item.quality > 0) {
                if (!sulfuras) {
                    item.quality = item.quality - 1;
                }
            }

            if (!sulfuras) {
                item.sellIn = item.sellIn - 1;
            }

            if (item.sellIn < 0) {
                if (item.quality > 0) {
                    if (!sulfuras) {
                        item.quality = item.quality - 1;
                    }
                }
            }
        }
        else {
            if (item.quality > 0) {
                if (!sulfuras) {
                    item.quality = item.quality - 1;
                }
            }

            if (!sulfuras) {
                item.sellIn = item.sellIn - 1;
            }

            if (item.sellIn < 0) {
                if (item.quality > 0) {
                    if (!sulfuras) {
                        item.quality = item.quality - 1;
                    }
                }
            }
        }
    }

    private void updateAgedBrie(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }

        item.sellIn = item.sellIn - 1;

        if (item.sellIn < 0) {
            if (item.quality < 50) {
                item.quality = item.quality + 1;
            }
        }
    }

    private void updateBackstage(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;

            if (item.sellIn < 11) {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;
                }
            }

            if (item.sellIn < 6) {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;
                }
            }
        }

        item.sellIn = item.sellIn - 1;

        if (item.sellIn < 0) {
            item.quality = 0;
        }
    }

    @Override
    public String toString() {
        return this.name + ", " + this.sellIn + ", " + this.quality;
    }
}
