package org.skypro.skyshop.model;

import org.skypro.skyshop.model.searchable.Searchable;

public class SearchResult {
    final String id;
    final String name;
    final String contentType;

    public SearchResult(String id, String name, String typeOfContent) {
        this.id = id;
        this.name = name;
        this.contentType = typeOfContent;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContentType() {
        return contentType;
    }

    public static SearchResult fromSearchable (Searchable searchable) {
        return new SearchResult(
                searchable.getId().toString(),
                searchable.getName(),
                searchable.getTypeOfContent()
        );
    }

}
