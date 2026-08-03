package org.skypro.skyshop.model.product;

import org.skypro.skyshop.model.searchable.Searchable;

import java.util.LinkedList;
import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {

    private final String name;
    private final UUID id;


    public Product(String productName, UUID id) {
        this.id = id;
        this.name = productName;
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя продукта не должно быть null или пустой строкой");
        }
    }

    public String getName() {
        return name;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name);
    }
}
