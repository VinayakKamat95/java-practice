package org.example;

public class Day5Recall {
    public static void main(String[] args) {
        int [] nums = {1, 3, 5, 8};
        int target = 8;
        System.out.println("hasPairWithSum :" + hasPairWithSum(nums, target));

        int [] nums1 = {1, 3, 5, 8};
        int target1 = 7;
        System.out.println("hasPairWithSum :" + hasPairWithSum(nums1, target1));

    }

    private static boolean hasPairWithSum(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int sum;
        while (left < right){
            sum = nums[left] + nums[right];
            if (sum == target){
                return true;
            }else if(sum < target){
                left++;
            }else {
                right --;
            }
        }
        return false;
    }
}
