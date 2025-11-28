package com.gildedrose.product;

import com.gildedrose.Item;

class AgedBrie extends Product {

    public AgedBrie(Item item) {
        super(item);
    }

    @Override
    public void updateQuality() {
        if (item.quality < 50) {
            increaseQuality();
        }
        if (item.sellIn < 0 && item.quality < 50) {
            increaseQuality();
        }
    }
}
