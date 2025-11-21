package rnd.dev.datastructure.removeDuplicates;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateFormUnsortedArray {
    public static int[] removeDuplicate(int[] numbers) {
        Set<Integer> hashSet = new LinkedHashSet<>();
        for (int number : numbers) {
            hashSet.add(number);
        }
        int[] removeArray = new int[hashSet.size()];
        int i = 0;
        for (int num : hashSet) {
            removeArray[i] = num;
            i++;

        }
        return removeArray;
    }

    public static void display(int[] numbers) {
        for (int num : numbers) {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {
        int[] numbers = {3, 1, 2, 1, 4, 5, 6, 23, 76, 23, 56, 2};
        display(removeDuplicate(numbers));
    }
}
