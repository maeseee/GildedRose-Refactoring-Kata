package com.gildedrose.product;

import com.gildedrose.Item;

class AgedBrie extends Product {

    @Override
    public void firstPart(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }

    @Override
    public void thirdPart(Item item) {
        if (item.sellIn < 0) {
            if (item.quality < 50) {
                item.quality = item.quality + 1;
            }
        }
    }
}
