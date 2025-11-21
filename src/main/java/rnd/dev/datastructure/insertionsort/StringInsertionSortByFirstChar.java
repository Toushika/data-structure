package rnd.dev.datastructure.insertionsort;

public class StringInsertionSortByFirstChar {
    public static String[] sort(String[] fruits) {
        for (int i = 1; i < fruits.length; i++) {
            String key = fruits[i];
            int j = i - 1;
            while (j >= 0 && (int) fruits[j].charAt(0) > (int) key.charAt(0)) {
                fruits[j + 1] = fruits[j];
                j--;
            }
            fruits[j + 1] = key;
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
