package com.gildedrose.product;

import com.gildedrose.Item;

public class Product {

    protected final Item item;

    public Product(Item item) {
        this.item = item;
    }

    public void updateProduct() {
        updateSellIn();
        updateQuality();
    }

    protected void updateQuality() {
        if (item.quality > 0) {
            decreaseQuality();
        }
        if (item.sellIn < 0 && item.quality > 0) {
            decreaseQuality();
        }
    }

    protected void updateSellIn() {
        decreaseSellIn();

    }

    protected void decreaseSellIn() {
        item.sellIn = item.sellIn - 1;
    }

    protected void decreaseQuality() {
        item.quality = item.quality - 1;
    }

    protected void increaseQuality() {
        item.quality = item.quality + 1;
    }
}
