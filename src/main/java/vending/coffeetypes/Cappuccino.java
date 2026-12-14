package vending.coffeetypes;

import vending.Logger;
import vending.decorator.Coffee;
import vending.enums.Ingredients;

import java.util.Map;

public class Cappuccino  extends Coffee {

    public Cappuccino(){
        this.coffeeType= "Cappuccino";
    }

    @Override
    public void addCondiments() {
        Logger.log("Adding whip to" + this.coffeeType);
    }

    @Override
    public int getPrice() {
        return 120;
    }

    @Override
    public Map<Ingredients, Integer> getRecipe() {
        return Map.of(Ingredients.MILK, 70, Ingredients.COFFEE, 7, Ingredients.WATER, 30);
    }
}
