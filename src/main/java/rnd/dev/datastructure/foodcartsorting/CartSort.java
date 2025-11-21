package rnd.dev.datastructure.foodcartsorting;

public class CartSort {

    public static FoodCart[] mergeSort(FoodCart[] foodCarts) {
        int length = foodCarts.length;
        int middle = foodCarts.length / 2;

        FoodCart[] leftFoodcart = new FoodCart[middle];
        FoodCart[] rightFoodCart = new FoodCart[length - middle];

        if (foodCarts.length <= 1) return foodCarts;

        for (int i = 0; i < middle; i++) {
            leftFoodcart[i] = foodCarts[i];
        }

        for (int j = middle; j < length; j++) {
            rightFoodCart[j - middle] = foodCarts[j];
        }

        return merge(mergeSort(leftFoodcart), mergeSort(rightFoodCart));

    }

    private static FoodCart[] merge(FoodCart[] leftFoodCart, FoodCart[] rightFoodcart) {
        FoodCart[] newFoodCarts = new FoodCart[leftFoodCart.length + rightFoodcart.length];
        int i = 0, l = 0, r = 0;

        while (l < leftFoodCart.length && r < rightFoodcart.length) {
           // if (leftFoodCart[l].getTotalItems() > rightFoodcart[r].getTotalItems()) {
            if (leftFoodCart[l].countHighestPriorityItem() > rightFoodcart[r].countHighestPriorityItem()) {
                newFoodCarts[i] = leftFoodCart[l];
                l++;
                i++;
            } else {
                newFoodCarts[i] = rightFoodcart[r];
                r++;
                i++;
            }

        }

        while (l < leftFoodCart.length) {
            newFoodCarts[i] = leftFoodCart[l];
            l++;
            i++;
        }

        while (r < rightFoodcart.length) {
            newFoodCarts[i] = rightFoodcart[r];
            r++;
            i++;
        }

        return newFoodCarts;

    }

    public static void display(FoodCart[] foodCarts) {
        for (FoodCart foodCart : foodCarts) {
            System.out.println(foodCart);
        }
    }


}
