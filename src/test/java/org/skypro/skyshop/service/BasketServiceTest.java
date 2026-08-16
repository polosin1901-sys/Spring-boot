package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTest {

    @BeforeEach
    void setUp() {
        this.basketService = new BasketService(productBasket, storageService);
    }

    @Mock
    private ProductBasket productBasket;
    @Mock
    private StorageService storageService;

    private BasketService basketService;

    @Test
    @DisplayName("Добавление несуществующего товара в корзину приводит к выбросу исключения")
    void testAddNoExistentProduct() {
        UUID nonexistentProductId = UUID.randomUUID();
        when(storageService.getProductById(nonexistentProductId)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> {
            basketService.checkProductsId(nonexistentProductId);
        }, "Нет подходящего продукта");
    }

    @Test
    @DisplayName("Добавление существующего товара вызывает метод addProduct у мока ProductBasket")
    void testAddExistentProduct() {
        UUID productId = UUID.randomUUID();
        Product product = new FixPriceProduct("Груша", productId);
        when(storageService.getProductById(productId)).thenReturn(Optional.of(product));
        basketService.checkProductsId(productId);
        verify(productBasket, only()).addProduct(productId);
    }

    @Test
    @DisplayName("Метод getUserBacket возвращает пустую корзину, если ProductBasket пуст")
    void testProductBasketIsEmpty() {
        when(productBasket.getBasket()).thenReturn(Collections.emptyMap());
        UserBasket userBasket = basketService.getUserBasket();
        assertTrue(userBasket.getBasketItem().isEmpty(), "Ожидается пустая корзина");
        assertEquals(0, userBasket.getTotal(), "Ожидается, что общая сумма равна 0");
    }

    @Test
    @DisplayName("Метод getUserBacket возвращает подходщую корзину, если в ProductBasket есть товары")
    void testProductBasketHasProducts() {
        UUID productId = UUID.randomUUID();
        Product product = new FixPriceProduct("Груша", productId);
        when(productBasket.getBasket()).thenReturn(Map.of(product.getId(), 1));
        when(storageService.getProductById(productId)).thenReturn(Optional.of(product));
        UserBasket userBasket = basketService.getUserBasket();
        assertFalse(userBasket.getBasketItem().isEmpty(), "Ожидается не пустая корзина");
        assertEquals(1, userBasket.getBasketItem().size(), "Ожидается, что в корзине будет один продукт");
        assertEquals(userBasket.getTotal(), product.getPrice(), "Ожидается тождественность общей цены и цены продукта");
    }
}
