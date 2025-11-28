package com.gildedrose.product;

public class ProductFactory {

    public static Product getProduct(String itemName) {
        if (itemName.startsWith("Aged Brie")) {
            return new AgedBrie();
        }
        if (itemName.startsWith("Backstage passes")) {
            return new Backstage();
        }
        if (itemName.startsWith("Sulfuras")) {
            return new Sulfuras();
        }
        return new Product();
    }
}
