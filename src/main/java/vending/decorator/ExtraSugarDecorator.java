package vending.decorator;

import vending.enums.Ingredients;
import vending.enums.Toppings;

import java.util.HashMap;
import java.util.Map;

public class ExtraSugarDecorator extends CoffeeDecorator{
    public static final int cost= 10;
    public static final Map<Ingredients, Integer> RECIPE_ADDITION= Map.of(Ingredients.SUGAR, 10);
    public ExtraSugarDecorator(Coffee coffee) {
        super(coffee);
    }


    @Override
    public String getCoffeeType() {
        return decoratedCoffe.getCoffeeType() + ", Extra Sugar";
    }

    @Override
    public int getPrice(){
        return decoratedCoffe.getPrice()+cost;
    }

    @Override
    public Map<Ingredients, Integer> getRecipe(){
        Map<Ingredients, Integer> recipes = new HashMap<>(decoratedCoffe.getRecipe());
        RECIPE_ADDITION.forEach(((ingredients, qty) ->
                recipes.merge(ingredients, qty, Integer::sum)));
        return recipes;
    }

}
