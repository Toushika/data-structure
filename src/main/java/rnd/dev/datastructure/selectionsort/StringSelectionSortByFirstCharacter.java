package rnd.dev.datastructure.selectionsort;

public class StringSelectionSortByFirstCharacter {
    public static String[] sort(String[] fruits) {
        for (int i = 0; i < fruits.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < fruits.length; j++) {
                if ((int) fruits[j].charAt(0) < (int) fruits[minIndex].charAt(0)) {
                    minIndex = j;
                }

            }
            if (minIndex != i) {
                String temp = fruits[i];
                fruits[i] = fruits[minIndex];
                fruits[minIndex] = temp;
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
