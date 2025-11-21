package rnd.dev.datastructure.selectionsort;

public class NumberSelectionSort {
    public static int[] sort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[minIndex] > nums[j]) {
                    minIndex = j;
                }

            }
            if (minIndex != i) {
                int temp = nums[i];
                nums[i] = nums[minIndex];
                nums[minIndex] = temp;
            }
        }
        return nums;
    }


    public static void display(int[] nums) {
        for (int num : nums) {
            System.out.println(num);
        }

    }

    public static void main(String[] args) {
        int[] nums = {23, 3, 5, 2, 90, 12, 4};
        display(sort(nums));
    }
}
