package LC_Practice;


import java.util.Arrays;

public class SortArrayByParity {

    public static int[] sortArrayByParity(int[] nums) {
        int i = 0, j = 1;

        while (j < nums.length) {
            if (nums[i] % 2 != 0 && nums[j] % 2 == 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
            else if (nums[i] % 2 == 0) {
                i++;
            }

            if (i == j) {
                j++;
            } else if (i < j) {
                j++;
            }
        }

        return nums;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArrayByParity(new int[]{3, 1, 2, 4})));
        System.out.println(Arrays.toString(sortArrayByParity(new int[]{0, 1})));
        System.out.println(Arrays.toString(sortArrayByParity(new int[]{2, 4, 1, 3})));
        System.out.println(Arrays.toString(sortArrayByParity(new int[]{1, 3, 5, 2, 4})));
    }
}
