package rnd.dev.datastructure.bubblesorting;

public class StringBubbleSortByFirstChar {
    private static String[] sort(String[] fruits) {
        for (int i = 0; i < fruits.length - 1; i++) {
            for (int j = 0; j < fruits.length - 1 - i; j++) {
                if ((int) fruits[j].charAt(0) > (int) fruits[j + 1].charAt(0)) {
                    String temp = fruits[j];
                    fruits[j] = fruits[j + 1];
                    fruits[j + 1] = temp;
                }
            }

        }
        return fruits;
    }

    private static void display(String[] fruits) {
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

    }

    public static void main(String[] args) {
        String[] fruits = {"Grapes", "Apple", "Guava", "Green Apple", "Banana", "Strawberry", "Birne"};
        display(sort(fruits));
    }
}
