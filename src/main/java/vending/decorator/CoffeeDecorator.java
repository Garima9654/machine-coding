package vending.decorator;

import vending.enums.Ingredients;

import java.util.Map;

public abstract class CoffeeDecorator extends Coffee{
protected Coffee decoratedCoffe;
    public CoffeeDecorator(Coffee coffee){
        decoratedCoffe= coffee;
    }

    @Override
    public void addCondiments() {
        decoratedCoffe.addCondiments();
    }

    @Override
    public int getPrice() {
        return decoratedCoffe.getPrice();
    }

    @Override
    public Map<Ingredients, Integer> getRecipe() {
        return decoratedCoffe.getRecipe();
    }

    @Override
    public void prepare() {
        decoratedCoffe.prepare();
    }
}
