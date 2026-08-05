package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> productMap;
    private final Map<UUID, Article> articleMap;

    public StorageService() {
        this.productMap = new HashMap<>();
        this.articleMap = new HashMap<>();
        initializeTestData();
    }

    public Collection<Product> getAllProducts() {
        System.out.println("Number of products: " + productMap.size());
        return productMap.values();
    }

    public Collection<Article> getAllArticles() {
        return articleMap.values();
    }

    public Collection<Searchable> getAllProductsAndArticles() {
        List<Searchable> allProductsAndArticles = new ArrayList<>();
        allProductsAndArticles.addAll(productMap.values());
        allProductsAndArticles.addAll(articleMap.values());
        return allProductsAndArticles;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(productMap.get(id));
    }

    private void initializeTestData() {
        Product product1 = new SimpleProduct("Яблоко", 10, UUID.randomUUID());
        Product product2 = new DiscountedProduct("Банан", 45, 15, UUID.randomUUID());
        Product product3 = new SimpleProduct("Вишня", 30, UUID.randomUUID());
        Product product4 = new FixPriceProduct("Черемша", UUID.randomUUID());
        Product product5 = new SimpleProduct("Огурцы", 50, UUID.randomUUID());
        Product product6 = new SimpleProduct("Картофель", 60, UUID.randomUUID());
        productMap.put(product1.getId(), product1);
        productMap.put(product2.getId(), product2);
        productMap.put(product3.getId(), product3);
        productMap.put(product4.getId(), product4);
        productMap.put(product5.getId(), product5);
        productMap.put(product6.getId(), product6);

        Article article1 = new Article("Яблоко", "Вкусные краснодарские яблоки", UUID.randomUUID());
        Article article2 = new Article("Банан", "Зелёные эквадорские бананы", UUID.randomUUID());
        Article article3 = new Article("Картофель", "Молодой белорусский картофель", UUID.randomUUID());
        Article article4 = new Article("Черемша", "Многолетнее травянистое растение рода Лук, самый ранний весенний источник зелени", UUID.randomUUID());
        articleMap.put(article1.getId(), article1);
        articleMap.put(article2.getId(), article2);
        articleMap.put(article3.getId(), article3);
        articleMap.put(article4.getId(), article4);
    }
}
