package org.example.recipesmanager.model;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum IngredientCategory {
    VEGETABLE("Овощи"),
    FRUIT("Фрукты"),
    BERRY("Ягоды"),
    MEAT("Мясо"),
    DAIRY("Молочные продукты"),
    CHEESE("Сыры"),
    FISH("Рыба"),
    SEAFOOD("Морепродукты"),
    GRAIN("Зерновые"),
    FLOUR("Мучные изделия"),
    CEREAL("Крупы"),
    PASTA("Паста"),
    BREAD("Хлеб"),
    LEGUME("Бобовые"),
    NUT("Орехи"),
    SEED("Семена"),
    MUSHROOM("Грибы"),
    EGG("Яйца"),
    OIL("Масла"),
    FAT("Жиры"),
    SPICE("Специи"),
    HERB("Травы"),
    CONDIMENT("Приправы"),
    SAUCE("Соусы"),
    BEVERAGE("Напитки"),
    ALCOHOL("Алкоголь"),
    SWEETENER("Подсластители"),
    CONFECTIONERY("Кондитерские изделия"),
    CHOCOLATE("Шоколад"),
    FERMENTED("Ферментированные продукты"),
    CANNED("Консервы"),
    PREPARED("Готовые продукты"),
    OTHER("Другое");

    private final String abbreviation_recipe;
    IngredientCategory(String abbreviation_recipe) {
        this.abbreviation_recipe = abbreviation_recipe;
    }
    public String getAbbreviation_recipe() {
        return abbreviation_recipe;
    }

    @JsonCreator
    public static IngredientCategory fromString(String value) {
        for (IngredientCategory category : IngredientCategory.values()) {
            if (category.getAbbreviation_recipe().equalsIgnoreCase(value) ||
                    category.name().equalsIgnoreCase(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Unknown category: " + value);
    }
}
