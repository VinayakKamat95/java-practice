package org.example;

import java.util.HashSet;
import java.util.Set;

public class Day3TwoPointers {
    public static void main(String[] args) {

        int[] checkDup = {1, 1, 2};
        System.out.println("containsDuplicate : " + containsDuplicate(checkDup));

        int[] checkDup1 = {1, 2, 3};
        System.out.println("containsDuplicate : " + containsDuplicate(checkDup1));

//        Problem 1: isPalindrome(String word)
//        Does it read the same in both directions?
//        "madam" → true
//        "test" → false
//        Hint: what can you return the moment two letters don't match? This has the same shape as containsDuplicate.

        String isPalindrome = "madam";
        System.out.println("isPalindrome : " + isPalindromeMethod(isPalindrome));

        String isPalindrome1 = "test";
        System.out.println("isPalindrome : " + isPalindromeMethod(isPalindrome1));

        String isPalindrome2 = "";
        System.out.println("isPalindrome : " + isPalindromeMethod(isPalindrome2));

        String isPalindrome3 = "a";
        System.out.println("isPalindrome : " + isPalindromeMethod(isPalindrome3));

        String isPalindrome4 = "abba";
        System.out.println("isPalindrome : " + isPalindromeMethod(isPalindrome4));

        String isPalindrome5 = "Madam";
        System.out.println("isPalindrome : " + isPalindromeMethod(isPalindrome5));

        String word = "login";
        System.out.println("reverseWord : " + reverseWord(word));

        String word1 = "abba";
        System.out.println("reverseWord : " + reverseWord(word1));

        String word2 = "a";
        System.out.println("reverseWord : " + reverseWord(word2));

        String word3 = "";
        System.out.println("reverseWord : " + reverseWord(word3));

        int[] nums = {1, 3, 5, 8};
        int target = 8;
        System.out.println("hasPairWithSum : " + hasPairWithSum(nums, target));

        int[] nums1 = {1, 3, 5, 8};
        int target1 = 7;
        System.out.println("hasPairWithSum : " + hasPairWithSum(nums1, target1));

        int[] nums2 = {4};
        int target2 = 8;
        System.out.println("hasPairWithSum : " + hasPairWithSum(nums2, target2));

        int[] nums3 = {};
        int target3 = 5;
        System.out.println("hasPairWithSum : " + hasPairWithSum(nums3, target3));
    }

// 1. left at the start, right at the end
// 2. while left < right: add the two numbers
// 3. equal to the target → ?
// 4. smaller than the target → ?
// 5. bigger than the target → ?
// 6. loop finished → ?

    // Time: O(n), Space: O(1)
    private static boolean hasPairWithSum(int[] nums, int target) {
        int left = 0;
        int right = nums.length -1;
        while (left < right){
            if(nums[left] + nums[right] == target){
                return true;
            }
            else if(nums[left] + nums[right] < target){
                left++;
            }
            else if(nums[left] + nums[right] > target){
                right--;
            }
        }
        return false;
    }

    // Time: O(n), Space: O(n)
    private static String reverseWord(String word) {
        char[] reverseWord = word.toCharArray();
        int left = 0;
        int right = word.length()-1;
        while (left < right){
            char temp = reverseWord[left];
            reverseWord[left] = reverseWord[right];
            reverseWord[right] = temp;
            left++;
            right--;
        }
        return new String(reverseWord);
    }

    // Time: O(n), Space: O(1)
        private static boolean isPalindromeMethod(String word) {
        word = word.toLowerCase();
        int left = 0;
        int right = word.length()-1;
        while (left < right){
            if(word.charAt(left) != word.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean containsDuplicate(int[] checkDupNum) {
        Set<Integer> checkDupNumSet = new HashSet<>();
        for (int n : checkDupNum) {
            if (!checkDupNumSet.add(n)) {
                return true;
            }
        }
        return false;
    }
}
