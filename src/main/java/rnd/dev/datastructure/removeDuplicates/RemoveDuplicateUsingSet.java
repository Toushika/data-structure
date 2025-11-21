package rnd.dev.datastructure.removeDuplicates;

import java.util.*;

public class RemoveDuplicateUsingSet {
    public static String[] removeDuplicate(String[] fruitList) {
        Set<String> fruitSet = new LinkedHashSet<>(Arrays.asList(fruitList));
        return fruitSet.toArray(new String[0]);
    }

    public static void display(String[] fruitList) {
        for (String fruit : fruitList) {
            System.out.println(fruit);
        }

    }

    public static void main(String[] args) {
        String[] fruitList = {"banana", "apple", "orange", "apple", "grape"};
        display(removeDuplicate(fruitList));

    }
}

