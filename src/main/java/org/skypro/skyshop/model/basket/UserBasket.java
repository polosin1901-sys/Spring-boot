package org.skypro.skyshop.model.basket;

import java.util.List;

public final class UserBasket {
    final List<BasketItem> basketItem;
    final int total;

    public UserBasket(List<BasketItem> basketItem) {
        this.basketItem = basketItem;
        this.total = basketItem.stream()
                .mapToInt(i -> i.product.getPrice() * i.amountOfProducts)
                .sum();
    }

    public List<BasketItem> getBasketItem() {
        return basketItem;
    }

    public int getTotal() {
        return total;
    }
}
