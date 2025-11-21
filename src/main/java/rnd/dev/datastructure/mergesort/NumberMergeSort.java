package rnd.dev.datastructure.mergesort;

public class NumberMergeSort {

    private static int[] mergeSort(int[] array) {
        int length = array.length;
        if (length <= 1) return array;
        int middle = length / 2;
        int[] leftArray = new int[middle];
        int[] rightArray = new int[length - middle];

        for (int i = 0; i < middle; i++) {
            leftArray[i] = array[i];
        }
        for (int j = middle; j < length; j++) {
            rightArray[j - middle] = array[j];
        }
        return merge(mergeSort(leftArray), mergeSort(rightArray));

    }

    private static int[] merge(int[] leftArray, int[] rightArray) {
        int leftSize = leftArray.length;
        int rightSize = rightArray.length;
        int[] newArray = new int[leftSize + rightSize];
        int i = 0, l = 0, r = 0;
        while (l < leftSize && r < rightSize) {
            if (leftArray[l] < rightArray[r]) {
                newArray[i] = leftArray[l];
                i++;
                l++;
            } else {
                newArray[i] = rightArray[r];
                i++;
                r++;
            }
        }

        while (l < leftSize) {
            newArray[i] = leftArray[l];
            i++;
            l++;
        }

        while (r < rightSize) {
            newArray[i] = rightArray[r];
            i++;
            r++;

        }
        return newArray;
    }

    private static void display(int[] nums) {
        for (int num : nums) {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {
        int[] nums = {8, 2, 5, 3, 4, 7, 6, 1};
        //display(sort(nums));
        display(mergeSort(nums));
    }
}
