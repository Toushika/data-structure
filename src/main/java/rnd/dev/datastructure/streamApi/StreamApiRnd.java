package rnd.dev.datastructure.streamApi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.LinkedTransferQueue;
import java.util.stream.Collectors;

public class StreamApiRnd {
    static String[] ch = {"A", "E", "I", "O", "U"};

    public static boolean checkIfStartWithVowel(String fruit) {
        for (String c : ch) {
            if (fruit.startsWith(c)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            numbers.add(i + 1);
        }

        System.out.println(numbers);

        List<Integer> newIntegerArray = numbers.stream()
                .filter(number -> number % 2 == 0)
                .map(number -> number * 5)
                .collect(Collectors.toList());

        System.out.println(newIntegerArray);

        int[] numberArray = numbers.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println(Arrays.toString(numberArray));

        List<String> fruits = Arrays.asList("Apple", "Banana", "Orange", "Mango", "Grapes", "Pineapple", "Papaya");

//        fruits.forEach(fruit -> System.out.println(fruit));
        List<String> vowelFruits = fruits.stream()
                .filter(fruit -> checkIfStartWithVowel(fruit))
                .collect(Collectors.toList());

        vowelFruits.forEach(fruit -> System.out.println(fruit));

        fruits.forEach(fruit -> System.out.println(fruit));
//        List<String> consonentFruits = fruits.stream()
//                .filter(fruit -> fruit.startsWith("^[^AEIOU].*")
//                                .c

        vowelFruits.forEach(fruit -> System.out.println(fruit));



    }
}
