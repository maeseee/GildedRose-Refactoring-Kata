package com.gildedrose.product;

import com.gildedrose.Item;

class Backstage extends Product {

    public Backstage(Item item) {
        super(item);
    }

    @Override
    public void updateQuality() {
        if (item.sellIn < 0) {
            item.quality = 0;
            return;
        }
        if (item.quality >= 50) {
            return;
        }

        increaseQuality();

        if (item.sellIn < 10) {
            increaseQuality();
        }

        if (item.sellIn < 5) {
            increaseQuality();
        }
    }
}
