package com.gildedrose.product;

import com.gildedrose.Item;

class AgedBrie extends Product {

    @Override
    public void updateQuality(Item item) {
        if (item.quality < 50) {
            increaseQuality(item);
        }
        if (item.sellIn < 0 && item.quality < 50) {
            increaseQuality(item);
        }
    }

    private void increaseQuality(Item item) {
        item.quality = item.quality + 1;
    }
}
