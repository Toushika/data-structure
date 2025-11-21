package rnd.dev.datastructure.foodcartsorting;

public class FoodCartMain {


    public static void main(String[] args) {
        FoodItem foodItem1 = new FoodItem(FoodCategory.FRUIT, "Apple");
        FoodItem foodItem2 = new FoodItem(FoodCategory.FRUIT, "Orange");
        FoodItem foodItem3 = new FoodItem(FoodCategory.FRUIT, "Banana");
        FoodItem foodItem4 = new FoodItem(FoodCategory.VEGETABLE, "Ladies finger");
        FoodItem foodItem5 = new FoodItem(FoodCategory.VEGETABLE, "Tomato");
        FoodItem foodItem6 = new FoodItem(FoodCategory.PROTEIN, "Fish");
        FoodItem foodItem7 = new FoodItem(FoodCategory.PROTEIN, "Beef");

        FoodItem[] foodItems = new FoodItem[7];
        foodItems[0] = foodItem1;
        foodItems[1] = foodItem2;
        foodItems[2] = foodItem3;
        foodItems[3] = foodItem4;
        foodItems[4] = foodItem5;
        foodItems[5] = foodItem6;
        foodItems[6] = foodItem7;

        FoodCart foodCart1 = new FoodCart(foodItems);

        FoodItem foodItem8 = new FoodItem(FoodCategory.FRUIT, "Orange");
        FoodItem foodItem9 = new FoodItem(FoodCategory.FRUIT, "Orange");
        FoodItem foodItem10 = new FoodItem(FoodCategory.PROTEIN, "Chicken");
        FoodItem foodItem11 = new FoodItem(FoodCategory.VEGETABLE, "Spinach");
        FoodItem foodItem12 = new FoodItem(FoodCategory.VEGETABLE, "Cauliflower");

        FoodItem[] foodItems2 = new FoodItem[5];

        foodItems2[0] = foodItem8;
        foodItems2[1] = foodItem9;
        foodItems2[2] = foodItem10;
        foodItems2[3] = foodItem11;
        foodItems2[4] = foodItem12;

        FoodCart foodCart2 = new FoodCart(foodItems2);


        FoodItem foodItem13 = new FoodItem(FoodCategory.FRUIT, "Orange");
        FoodItem foodItem14 = new FoodItem(FoodCategory.FRUIT, "Orange");
        FoodItem foodItem15 = new FoodItem(FoodCategory.PROTEIN, "Chicken");
        FoodItem foodItem16 = new FoodItem(FoodCategory.VEGETABLE, "Spinach");
        FoodItem foodItem17 = new FoodItem(FoodCategory.VEGETABLE, "Cauliflower");
        FoodItem foodItem18 = new FoodItem(FoodCategory.PROTEIN, "Beef");
        FoodItem foodItem19 = new FoodItem(FoodCategory.PROTEIN, "Lentils");
        FoodItem foodItem20 = new FoodItem(FoodCategory.PROTEIN, "Mutton");

        FoodItem[] foodItems3 = new FoodItem[8];

        foodItems3[0] = foodItem13;
        foodItems3[1] = foodItem14;
        foodItems3[2] = foodItem15;
        foodItems3[3] = foodItem16;
        foodItems3[4] = foodItem17;
        foodItems3[5] = foodItem18;
        foodItems3[6] = foodItem19;
        foodItems3[7] = foodItem20;


        FoodCart foodCart3 = new FoodCart(foodItems3);

//        System.out.println("Food cart 1 - ");
//        System.out.println(foodCart1);
//
//        System.out.println("Food cart 2 - ");
//        System.out.println(foodCart2);
//
//        System.out.println("Food cart 3 - ");
//        System.out.println(foodCart3);

        FoodCart[] foodCarts = {foodCart1, foodCart2, foodCart3};
        CartSort.display(CartSort.mergeSort(foodCarts));

    }
}
