package LC_Practice;


public class MoveZeroes {

    public static void moveZeroes(int[] nums) {
        int i = 0, j = 1;

        while (j < nums.length) {
            if (nums[i] == 0 && nums[j] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
            else if (nums[i] != 0) {
                i++;
            }
            j++;
        }
    }

    public static void main(String[] args) {
        /*
        LC-283  move zeros to the end
        Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.

Note that you must do this in-place without making a copy of the array.



Example 1:

Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]
Example 2:

Input: nums = [0]
Output: [0]


Constraints:

1 <= nums.length <= 104
-231 <= nums[i] <= 231 - 1


Follow up: Could you minimize the total number of operations done?
         */
        int[] arr1 = {0, 1, 0, 3, 12};
        moveZeroes(arr1);
        System.out.println(java.util.Arrays.toString(arr1));

        int[] arr2 = {0, 0, 1};
        moveZeroes(arr2);
        System.out.println(java.util.Arrays.toString(arr2));

        int[] arr3 = {1, 2, 3, 0, 0};
        moveZeroes(arr3);
        System.out.println(java.util.Arrays.toString(arr3));

        int[] arr4 = {0, 0, 0};
        moveZeroes(arr4);
        System.out.println(java.util.Arrays.toString(arr4));
    }
}

