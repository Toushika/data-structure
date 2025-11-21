package rnd.dev.datastructure.mergesort;

public class StringMergeSortByFirstCharacter {

    public static String[] sort(String[] fruits) {
        int length = fruits.length;
        int leftArrayLength = length / 2;
        int rightArrayLength = length - leftArrayLength;

        String[] leftArray = new String[leftArrayLength];
        String[] rightArray = new String[rightArrayLength];

        if (fruits.length <= 1) {
            return fruits;
        }


        for (int i = 0; i < leftArrayLength; i++) {
            leftArray[i] = fruits[i];
        }
        for (int j = leftArrayLength; j < length; j++) {
            rightArray[j - leftArrayLength] = fruits[j];
        }
        return merge(sort(leftArray), sort(rightArray));

    }

    public static String[] merge(String[] leftArray, String[] rightArray) {
        String[] fruits = new String[leftArray.length + rightArray.length];
        int i = 0, l = 0, r = 0;

        while (l < leftArray.length && r < rightArray.length) {
            if ((int) leftArray[l].charAt(0) < (int) rightArray[r].charAt(0)) {
                fruits[i] = leftArray[l];
                i++;
                l++;
            } else {
                fruits[i] = rightArray[r];
                i++;
                r++;
            }
        }
        while (l < leftArray.length) {
            fruits[i] = leftArray[l];
            i++;
            l++;
        }

        while (r < rightArray.length) {
            fruits[i] = rightArray[r];
            i++;
            r++;
        }
        return fruits;
    }


    private static void display(String[] fruits) {
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }

    public static void main(String[] args) {
        String[] fruits = {"Grapes", "Apple", "Guava", "Green Apple", "Banana", "Strawberry", "Birne"};
        display(sort(fruits));
    }

}
