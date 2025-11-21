package rnd.dev.datastructure.insertionsort;

public class NumberInsertionSort {

    public static int[] sort(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            int temp = nums[i];
            int j = i - 1;
            while (j >= 0 && nums[j] > temp) {
                nums[j + 1] = nums[j];
                j--;

            }
            nums[j + 1] = temp;

        }
        return nums;
    }

    public static void display(int[] nums) {
        for (int num : nums) {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {
        int[] nums = {34, 3, 5, 6, 89, 98, 2, 45};
        display(sort(nums));
    }
}
