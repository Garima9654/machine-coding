package vending.decorator;

import vending.Logger;
import vending.enums.Ingredients;

import java.util.Map;

public abstract class Coffee {
    protected String coffeeType="unknown type";

    public String getCoffeeType() {
        return coffeeType;
    }

    public void prepare() {
        Logger.log("\nPreparing your " + this.getCoffeeType() + "...");
        grindBeans();
        brew();
        addCondiments(); // The "hook" for base coffee types
        pourIntoCup();
        Logger.log(this.getCoffeeType() + " is ready!");
    }

    // Common steps
    private void grindBeans() { Logger.log("- Grinding fresh coffee beans."); }
    private void brew() { Logger.log("- Brewing coffee with hot water."); }
    private void pourIntoCup() { Logger.log("- Pouring into a cup."); }

    public abstract void addCondiments();
    public abstract int getPrice();
    public abstract Map<Ingredients, Integer> getRecipe();
}
