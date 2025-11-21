package rnd.dev.datastructure.bubblesorting;

public class NumberBubbleSorting {
    public static void main(String[] args) {
        int[] nums = {9, 10, 8, 2, 7, 3, 6, 1, 4, 5};
        display(sort(nums));
    }

    public static int[] sort(int[] numbers) {
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - i - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        return numbers;
    }

    public static void display(int[] numbers) {
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}
