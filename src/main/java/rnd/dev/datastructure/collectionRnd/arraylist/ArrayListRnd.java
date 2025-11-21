package rnd.dev.datastructure.collectionRnd.arraylist;

import rnd.dev.datastructure.studentSort.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayListRnd {

    public static void main(String[] args) {
        List<String> fruitList = new ArrayList<>();
        fruitList.add("Pineapple");
        fruitList.add("Apple");
        fruitList.add("Grapes");
        fruitList.add("Pomegranate");
        fruitList.add("Banana");
        fruitList.add("Orange");
        System.out.println("All fruitList -- " + fruitList);

//        fruitList.removeFirst();
//        System.out.println("After removing first -- " + fruitList);
//
//        fruitList.removeLast();
//        System.out.println("After removing last -- " + fruitList);
//
//        fruitList.remove(1);
//        System.out.println("After removing 1 element -- " + fruitList);
//
//        fruitList.remove("Apple");
//        System.out.println("After removing Apple -- " + fruitList);

//        fruitList.removeAll(fruitList);
//        System.out.println("After removing all element -- " + fruitList);

//        Collections.sort(fruitList);
//        System.out.println("After Sorting -- " + fruitList);
//        fruitList.sort(Collections.reverseOrder());
//        System.out.println("After Sorting revesrse order -- " + fruitList);

        List<String> sorttedFruitList = fruitList.stream()
                .sorted()
                .toList();

        System.out.println("Sorted -- " + sorttedFruitList);

        List<String> fruitListStartWithP = fruitList.stream()
                .filter(fruit -> fruit.startsWith("P"))
                .collect(Collectors.toList());

        System.out.println("fruitListStartWithP -- " + fruitListStartWithP);

        List<String> lowerCaseFruitList = fruitList.stream()
                .map(fruit -> fruit.toLowerCase())
                .collect(Collectors.toList());

        System.out.println("Lower Case Fruit List -- " + lowerCaseFruitList);






    }
}
