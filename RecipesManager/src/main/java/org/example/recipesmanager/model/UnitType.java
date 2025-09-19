package org.example.recipesmanager.model;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum UnitType {
    GRAMS("г"), MILLILITERS("мл"), PIECES("шт"),
    TEASPOONS("ч.л."), TABLESPOONS("ст.л."), CUPS("стакан");

    private final String abbreviation;
    UnitType(String abbreviation) {
        this.abbreviation = abbreviation;
    }
    public String getAbbreviation() {
        return abbreviation;
    }

    @JsonCreator
    public static UnitType fromString(String value) {
        for (UnitType unit : UnitType.values()) {
            if (unit.abbreviation.equalsIgnoreCase(value) ||
                    unit.name().equalsIgnoreCase(value)) {
                return unit;
            }
        }
        throw new IllegalArgumentException("Unknown unit type: " + value);
    }
}
