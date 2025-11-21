package rnd.dev.datastructure.string;

import java.util.Arrays;

public class StringLearning {

    private static String concatString(String s1) {
        s1 = "world";
        s1 = s1.concat(" meao");
        return s1;
    }

    private static String[] generateStringArray(String text) {
        String[] str = text.split("\\s+");
        System.out.println(Arrays.toString(str));
        System.out.println("length of String array " + str.length);
        return str;
    }

    private static boolean checkStringEquality(String s2, String s3) {
        if (s2 == s3) {
            return Boolean.TRUE;
        } else {
            System.out.println(Boolean.FALSE);
            return Boolean.FALSE;
        }
    }

    private static int getIndexOfText(String text, char ch) {
        int position = text.indexOf(ch);
        System.out.println("Index of " + ch + " : " + position);
        return position;
    }

    private static String getSubString(String text, int beginIndex, int endIndex) {
        String newString = text.substring(beginIndex, endIndex);
        return newString;
    }

    private static char getCharAtPosition(String text, int pos) {
        char ch = text.charAt(pos);
        return ch;

    }

    private static String replaceChar(String text, char oldChar, char newChar) {
        text = text.replace(oldChar, newChar);
        return text;

    }

    private static int getLastIndex(String text, char ch) {
        return text.lastIndexOf(ch);
    }

    private static String reverseString(String text) {
        String reverString = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reverString += text.charAt(i);
        }
        return reverString;
    }


    public static void main(String[] args) {
        String s1 = "hello";
        System.out.println(concatString(s1));

        String text = "This is a programming test";
        generateStringArray(text);


        String s2 = "hello";
        String s3 = new String("hello");
        checkStringEquality(s2, s3);

        System.out.println("Index of p - " + getIndexOfText(text, 'p'));

        System.out.println("New Sub String -" + getSubString(text, 0, 8));

        System.out.println("Char at Position 3 - " + getCharAtPosition(text, 3));

        System.out.println("After Replacing character m - " + replaceChar(text, 'm', '3'));


        System.out.println("Last Index of m - " + getLastIndex(text, 'm'));

        System.out.println(reverseString(text));

        System.out.println(text.codePointAt(0));


    }

}
