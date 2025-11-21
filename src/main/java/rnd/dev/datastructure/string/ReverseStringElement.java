package rnd.dev.datastructure.string;

import java.util.Arrays;

public class ReverseStringElement {
    public static String[] reverseElement(String[] fruits) {
        String[] reverseArray = new String[fruits.length];
        int i = 0;
        for (String string : fruits) {
            StringBuilder sb = new StringBuilder(string);
            reverseArray[i] = sb.reverse().toString();
            i++;
        }
        return reverseArray;
    }

    public static void display(String[] fruits) {
        System.out.println(Arrays.toString(fruits));
    }

    public static void main(String[] args) {
        String[] fruitList = {"Apple", "Banana", "Orange", "Grape", "Pineapple"};
        String[] reverseArray = reverseElement(fruitList);
        display(reverseArray);

    }
}
