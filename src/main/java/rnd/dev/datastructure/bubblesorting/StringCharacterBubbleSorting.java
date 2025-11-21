package rnd.dev.datastructure.bubblesorting;

public class StringCharacterBubbleSorting {
    public static char[] sort(String text) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            for (int j = 0; j < chars.length - 1 - i; j++) {
                if ((int) chars[j] > (int) chars[j + 1]) {
                    char temp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = temp;
                }
            }
        }
        return chars;
    }

    public static void display(char[] chars) {
        for (char ch : chars) {
            System.out.print(ch + " ");
        }
    }

    public static void main(String[] args) {
        display(sort("programming"));
    }
}
