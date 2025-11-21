package rnd.dev.datastructure.removeDuplicates;

public class RemoveDuplicateStringFromUnSortedArray {
    public static void main(String[] args) {
        String[] fruits = {"apple", "Apple", "banana", "Orange", "orange", "grapes"};
        removeDuplicate(fruits);
    }

    public static void removeDuplicate(String[] fruits) {
        int i = 0;
        for (int j = 1; j < fruits.length; j++) {
            if (!fruits[i].equalsIgnoreCase(fruits[j])) {
                i++;
                fruits[i] = fruits[j];
            }
        }
        for (int k = 0; k < i + 1; k++) {
            System.out.println(fruits[k]);
        }
    }
}
