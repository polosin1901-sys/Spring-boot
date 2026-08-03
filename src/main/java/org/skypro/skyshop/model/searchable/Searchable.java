package org.skypro.skyshop.model.searchable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

public interface Searchable {
    @JsonIgnore
    String searchTerm();
    @JsonIgnore
    String getTypeOfContent();

    String getName();

    default String getStringRepresentation() {
        return getName() + " - " + getTypeOfContent();
    }

    UUID getId();

}
