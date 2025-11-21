package rnd.dev.datastructure.foodcartsorting;

public enum FoodCategory {
    FRUIT(1),
    VEGETABLE(2),
    PROTEIN(3);

    private final int priority;

    FoodCategory(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return this.priority;
    }
}
