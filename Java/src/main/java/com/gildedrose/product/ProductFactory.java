package com.gildedrose.product;

import com.gildedrose.Item;

public class ProductFactory {

    public static Product getProduct(Item item) {
        if (item.name.startsWith("Aged Brie")) {
            return new AgedBrie(item);
        }
        if (item.name.startsWith("Backstage passes")) {
            return new Backstage(item);
        }
        if (item.name.startsWith("Sulfuras")) {
            return new Sulfuras(item);
        }
        return new Product(item);
    }
}
