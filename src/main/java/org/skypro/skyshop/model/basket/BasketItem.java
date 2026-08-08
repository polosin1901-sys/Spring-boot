package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;

public final class BasketItem {
    final Product product;
    final int amountOfProducts;

    public BasketItem(Product product, int amountOfProducts) {
        this.product = product;
        this.amountOfProducts = amountOfProducts;
    }


}
