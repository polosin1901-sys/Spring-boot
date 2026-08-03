package org.skypro.skyshop.model.article;

import org.skypro.skyshop.model.searchable.Searchable;

import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable {
    private final String nameOfArticle;
    private final String textOfArticle;
    private final UUID id;



    public Article(String nameOfArticle, String textOfArticle, UUID id) {
        this.nameOfArticle = nameOfArticle;
        this.textOfArticle = textOfArticle;
        this.id = id;
    }

    public String getNameOfArticle() {
        return nameOfArticle;
    }

    public String getTextOfArticle() {
        return textOfArticle;
    }
    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public String toString() {
        return getName() + "\n" + textOfArticle;
    }

    @Override
    public String getTypeOfContent() {
        return "ARTICLE";
    }

    @Override
    public String getName() {
        return getNameOfArticle();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(nameOfArticle, article.nameOfArticle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nameOfArticle);
    }

    @Override
    public String searchTerm() {
        return getNameOfArticle() + getTextOfArticle();
    }
}
