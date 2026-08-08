package org.skypro.skyshop.errors;

public final class ShopError {

    final String code;
    final String message;

    public ShopError(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
