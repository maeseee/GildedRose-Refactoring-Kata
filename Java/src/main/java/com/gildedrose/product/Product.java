package com.gildedrose.product;

import com.gildedrose.Item;

public class Product {
    public void firstPart(Item item) {
        if (item.quality > 0) {
            decreaseQuality(item);
        }
    }

    public void secondPart(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    public void thirdPart(Item item) {
        if (item.sellIn < 0) {
            if (!item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                if (item.quality > 0) {
                    decreaseQuality(item);
                }
            } else {
                item.quality = 0;
            }
        }
    }

    protected void decreaseQuality(Item item) {
        item.quality = item.quality - 1;
    }
}
