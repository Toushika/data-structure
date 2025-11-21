package rnd.dev.datastructure.findingOccurance;

import java.util.HashMap;
import java.util.Map;

public class WordOccurance {
    public static Map<String, Integer> findOccurance(String text) {
        text = text.replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase();
        String[] wordArrays = text.split("\\s+");
        Map<String, Integer> hashmap = new HashMap<>();
        for (String word : wordArrays) {
            hashmap.put(word, hashmap.getOrDefault(word, 0) + 1);
        }
        return hashmap;
    }

    public static void display(Map<String, Integer> occurance) {
        for (Map.Entry<String, Integer> entry : occurance.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

    }

    public static void main(String[] args) {
        String text = "Java is a powerful programming language. It is widely used for building web applications, mobile apps, and enterprise software. Many developers love Java because of its simplicity, reliability, and portability. However, learning Java can be challenging at first. Practice, patience, and persistence are key to mastering it. Additionally, Java has a large community, lots of libraries, and regular updates. By writing code daily, you can improve your skills, understand advanced concepts, and build impressive projects.";
        display(findOccurance(text));
    }
}
