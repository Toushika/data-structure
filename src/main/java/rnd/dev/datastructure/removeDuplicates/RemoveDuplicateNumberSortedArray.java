package rnd.dev.datastructure.removeDuplicates;

public class RemoveDuplicateNumberSortedArray {
    public static int removeDuplicate(int[] nums) {
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[i] != nums[j]) {
                i++;
                nums[i] = nums[j];
            }
        }

        return i+1;
    }

    public static void display(int[] nums) {
        for (int num : nums) {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 3, 3, 4};
        int size = removeDuplicate(nums);
        for (int i =0; i< size; i++){
            System.out.println(nums[i]);
        }
    }
}
