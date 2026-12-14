package vending.coffeetypes;

import vending.decorator.Coffee;
import vending.enums.Ingredients;

import java.util.Map;

public class Latte extends Coffee {
    @Override
    public void addCondiments() {

    }

    @Override
    public int getPrice() {
        return 150;
    }

    @Override
    public Map<Ingredients, Integer> getRecipe() {
        return Map.of(Ingredients.MILK, 70, Ingredients.COFFEE, 10, Ingredients.WATER, 30, Ingredients.SUGAR, 10);
    }
}
