package com.gildedrose.product;

import com.gildedrose.Item;

class AgedBrie extends Product {

    @Override
    public void updateQuality(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }

    @Override
    protected void updateQualityConcerningSellIn(Item item) {
        if (item.sellIn < 0 && item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }
}
