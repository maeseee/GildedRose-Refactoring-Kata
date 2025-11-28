package com.gildedrose.product;

public class ProductFactory {

    public static Product getProduct(String itemName) {
        if (itemName.startsWith("Aged Brie")) {
            return new AgedBrie();
        }
        if (itemName.startsWith("Backstage passes")) {
            return new Backstage();
        }
        return new Product();
    }
}
