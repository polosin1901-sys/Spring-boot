package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;


import java.util.Collection;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StorageServiceTest {

    @BeforeEach
    void setUp() {
        this.searchService = new SearchService(storageService);
    }

    @Mock
    private StorageService storageService;

    private SearchService searchService;

    Product product1 = new SimpleProduct("Яблоко", 10, UUID.randomUUID());
    Product product2 = new DiscountedProduct("Банан", 45, 15, UUID.randomUUID());

    @Test
    @DisplayName("Поиск в случае отсутствия объектов в StorageService")
    void testSearchWhenStorageIsEmpty() {
        when(storageService.getAllProductsAndArticles()).thenReturn(List.of());
        Collection<SearchResult> actual = searchService.search("Something");
        assertTrue(actual.isEmpty());
    }

    @Test
    @DisplayName("Поиск в случае, если объекты в StorageService есть, но нет подходящего.")
    void testSearchNoSuitableObject() {
        when(storageService.getAllProductsAndArticles()).thenReturn(List.of(product1, product2));
        Collection<SearchResult> actual = searchService.search("Груша");
        assertTrue(actual.isEmpty(), "Нет подходящего объекта");
    }

    @Test
    @DisplayName("Поиск, когда есть подходящий объект в StorageService")
    void testSearchHasSuitableObject() {
        when(storageService.getAllProductsAndArticles()).thenReturn(List.of(product1, product2));
        Collection<SearchResult> actual = searchService.search("Яблоко");
        assertEquals(1, actual.size());
    }
}
