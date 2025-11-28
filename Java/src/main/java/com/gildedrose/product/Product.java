package com.gildedrose.product;

import com.gildedrose.Item;

public class Product {
    public void updateProduct(Item item) {
        updateQuality(item);
        updateSellIn(item);
        updateQualityConcerningSellIn(item);
    }

    protected void updateQuality(Item item) {
        if (item.quality > 0) {
            decreaseQuality(item);
        }
    }

    protected void updateSellIn(Item item) {
        decreaseSellIn(item);

    }

    protected void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    protected void decreaseQuality(Item item) {
        item.quality = item.quality - 1;
    }

    protected void updateQualityConcerningSellIn(Item item) {
        if (item.sellIn < 0 && item.quality > 0) {
            decreaseQuality(item);
        }
    }
}
