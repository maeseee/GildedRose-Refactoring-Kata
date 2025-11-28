package com.gildedrose.product;

import com.gildedrose.Item;

class Sulfuras extends Product {

    public Sulfuras(Item item) {
        super(item);
    }

    @Override
    protected void decreaseSellIn() {
        // Intentionally left empty
    }

    @Override
    protected void decreaseQuality() {
        // Intentionally left empty
    }
}
