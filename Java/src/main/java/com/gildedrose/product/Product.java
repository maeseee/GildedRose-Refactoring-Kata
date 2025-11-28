package com.gildedrose.product;

import com.gildedrose.Item;

public class Product {
    public void firstPart(Item item) {
        if (item.quality > 0) {
            if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
                item.quality = item.quality - 1;
            }
        }
    }

    public void secondPart(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    public void thirdPart(Item item) {
        if (!item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
            if (item.quality > 0) {
                if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
                    item.quality = item.quality - 1;
                }
            }
        } else {
            item.quality = 0;
        }
    }
}
