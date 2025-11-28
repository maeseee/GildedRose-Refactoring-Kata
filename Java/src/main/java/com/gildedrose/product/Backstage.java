package com.gildedrose.product;

import com.gildedrose.Item;

class Backstage extends Product {

    @Override
    public void updateQuality(Item item) {
        if (item.sellIn < 0) {
            item.quality = 0;
            return;
        }
        if (item.quality >= 50) {
            return;
        }

        increaseQuality(item);

        if (item.sellIn < 10) {
            increaseQuality(item);
        }

        if (item.sellIn < 5) {
            increaseQuality(item);
        }
    }
}
