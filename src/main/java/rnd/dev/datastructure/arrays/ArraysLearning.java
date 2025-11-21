package rnd.dev.datastructure.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArraysLearning {

    public static String[] copyElement(String[] fruits) {
        String[] newFruits = Arrays.copyOf(fruits, fruits.length);
        System.out.println("After Copying in new Array - ");
        System.out.println(Arrays.toString(newFruits));
        return newFruits;
    }

    public static String[] sort(String[] fruits) {
        System.out.println("After Soring - ");
        Arrays.sort(fruits);
        System.out.println(Arrays.toString(fruits));
        return fruits;
    }

    public static String[] reverseSort(String[] fruits) {
        System.out.println("After reverse Sorting - ");
        Arrays.sort(fruits, Collections.reverseOrder());
        System.out.println(Arrays.toString(fruits));
        return fruits;
    }

    public static String[] copyElementWithRange(String[] fruits) {
        System.out.println("After Copy 3-5  element - ");
        String[] newFruits = Arrays.copyOfRange(fruits, 3, 5);
        System.out.println(Arrays.toString(newFruits));
        return fruits;
    }

    public static List<String> convertToList(String[] fruits) {
        List<String> fruitList = Arrays.asList(fruits);
        fruitList.set(0, "Dates");
        System.out.println(Arrays.toString(fruits));
        System.out.println(fruitList.toString());
        return fruitList;

        // so it is just showing original array as list but the element are same
    }

    public static List<String> convertToNewList(String[] fruits) {
        List<String> fruitList = new ArrayList<>(Arrays.asList(fruits));
        fruitList.add("Orange");
        System.out.println(fruitList);
        return fruitList;
    }


    public static void main(String[] args) {
        String[] fruits = {"Apple", "Banana", "Kiwi", "Grapes", "Pineapple", "Watermelon", "Pomegranate"};
//        sort(fruits);
//        copyElement(fruits);
//        reverseSort(fruits);
//        copyElementWithRange(fruits);
        //convertToList(fruits);
        convertToNewList(fruits);

    }
}
