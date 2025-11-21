package rnd.dev.datastructure.foodcartsorting;

public class FoodCart {
    private FoodItem[] foodItems;

    public FoodCart(FoodItem[] foodItems) {
        this.foodItems = foodItems;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (FoodItem foodItem : foodItems) {
            if (foodItem != null) {
                stringBuilder.append(foodItem.getFoodCategory())
                        .append(" - ")
                        .append(foodItem.getName())
                        .append("\n");
            }
        }
        return stringBuilder.toString();
    }


    public int getTotalItems() {
        int count = 0;
        for (FoodItem item : foodItems) {
            if (item != null) {
                count++;
            }
        }
        return count;
    }

    public int countHighestPriorityItem() {
        int maxPriority = getMaxPriority();

        int count = 0;
        for (FoodItem item : foodItems) {
            if (item.getFoodCategory().getPriority() == maxPriority) {
                count++;
            }
        }
        return count;
    }

    private int getMaxPriority() {
        int maxPriority = 0;
        for (FoodItem item : foodItems) {
            if (item.getFoodCategory().getPriority() > maxPriority) {
                maxPriority = item.getFoodCategory().getPriority();
            }
        }
        return maxPriority;
    }


}
