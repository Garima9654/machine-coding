package vending.coffeetypes;

import vending.decorator.Coffee;
import vending.enums.Ingredients;

import java.util.Map;

public class Espresso extends Coffee {

    public Espresso(){
        this.coffeeType= "Espresso";
    }

    @Override
    public void addCondiments() {

    }

    @Override
    public int getPrice() {
        return 100;
    }

    @Override
    public Map<Ingredients, Integer> getRecipe() {
        return Map.of(Ingredients.MILK, 70, Ingredients.COFFEE, 7, Ingredients.WATER, 30, Ingredients.SUGAR, 10);
    }
}
