package rnd.dev.datastructure.findingOccurance;

import java.util.HashMap;
import java.util.Map;

public class NumberFrequency {
    public static Map<Integer, Integer> numberFrequency(int[] numbers) {
        Map<Integer, Integer> hashmap = new HashMap<>();
        for (int num : numbers) {
            hashmap.put(num, hashmap.getOrDefault(num, 0) + 1);
        }
        return hashmap;
    }

    public static void display(Map<Integer, Integer> hashmap) {
        for (Map.Entry<Integer, Integer> mapEntry : hashmap.entrySet()) {
            System.out.println(mapEntry.getKey() + " : " + mapEntry.getValue());
        }
    }

    public static void main(String[] args) {
        int[] numbers = {1, 1, 1, 3, 5, 77, 8, 7, 0, 2, 77, 0, 9};
        display(numberFrequency(numbers));
    }
}
