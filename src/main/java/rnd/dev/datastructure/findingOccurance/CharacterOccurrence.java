package rnd.dev.datastructure.findingOccurance;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccurrence {
    public static void main(String[] args) {
        display(findCharacters("Programming"));
    }

    public static void display(Map<Character, Integer> hashMap) {
        for (Map.Entry<Character, Integer> entry : hashMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

    }

    public static Map<Character, Integer> findCharacters(String text) {
        HashMap<Character, Integer> characterOccurence = new HashMap<>();
        char[] textCharArray = text.toCharArray();
        for (char ch : textCharArray) {
            characterOccurence.put(ch, characterOccurence.getOrDefault(ch, 0) + 1);
        }
        return characterOccurence;
    }
}
