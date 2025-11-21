package rnd.dev.datastructure.foodcartsorting;

public class FoodItem {

    private FoodCategory foodCategory;
    private String name;

    public FoodItem(FoodCategory foodCategory, String name) {
        this.foodCategory = foodCategory;
        this.name = name;
    }

    public FoodCategory getFoodCategory() {
        return this.foodCategory;
    }

    public String getName() {
        return this.name;
    }
}
