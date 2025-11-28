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
}
