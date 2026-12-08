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
        /*
        LC-905 sort array by parity
        Given an integer array nums, move all the even integers at the beginning of the array followed by all the odd integers.

Return any array that satisfies this condition.



Example 1:

Input: nums = [3,1,2,4]
Output: [2,4,3,1]
Explanation: The outputs [4,2,3,1], [2,4,1,3], and [4,2,1,3] would also be accepted.
Example 2:

Input: nums = [0]
Output: [0]


Constraints:

1 <= nums.length <= 5000
0 <= nums[i] <= 5000
         */
        System.out.println(Arrays.toString(sortArrayByParity(new int[]{3, 1, 2, 4})));
        System.out.println(Arrays.toString(sortArrayByParity(new int[]{0, 1})));
        System.out.println(Arrays.toString(sortArrayByParity(new int[]{2, 4, 1, 3})));
        System.out.println(Arrays.toString(sortArrayByParity(new int[]{1, 3, 5, 2, 4})));
    }
}
