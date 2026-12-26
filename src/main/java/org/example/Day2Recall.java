package org.example;

import java.util.*;

public class Day2Recall {
    public static void main(String[] args) {
        System.out.println("mostFrequent word: " + mostFrequent("success"));
        System.out.println("mostFrequent word:" + mostFrequent("banana"));

        int[] nums = {4, 7, 4};
        System.out.println(nums[0]);       //4
        System.out.println(nums.length);   //3

        for (int n : nums) {
            System.out.println(n);       // 4, 7, 4
        }
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            System.out.println(n + " " + seen.add(n));
        }

//        Problem 1: containsDuplicate(int[] nums)
//        {1, 2, 3, 1} → true
//        {1, 2, 3} → false
//        Hint: what does add() return when the number is already there?
        int[] checkDup = {4, 7, 4};
        System.out.println("containsDuplicate :" + containsDuplicate(checkDup) );

        int[] checkDup1 = {1, 2, 3, 1};
        System.out.println("containsDuplicate :" + containsDuplicate(checkDup1) );

        int[] checkDup2 = {1, 2, 3};
        System.out.println("containsDuplicate :" + containsDuplicate(checkDup2) );

//        Problem 2: firstRepeating(String word)
//        Return the first letter you meet for the second time.
//        "automation" → a
//        "swiss" → s
//        "abc" → _
//        Hint: this needs only one pass.
        String word= "abc";
        System.out.println("firstRepeating :" + firstRepeating(word));

        String word1= "automation";
        System.out.println("firstRepeating :" + firstRepeating(word1));

        String word2= "abc";
        System.out.println("firstRepeating :" + firstRepeating(word2));

        String word3= "";
        System.out.println("firstRepeating :" + firstRepeating(word3));

//        Problem 3: removeDuplicates(String word)
//        Keep only the first time each letter appears.
//        "banana" → "ban"
//        "success" → "suce"

        String word4= "banana";
        System.out.println("removeDuplicates :" + removeDuplicates(word4));

        String word5= "success";
        System.out.println("removeDuplicates :" + removeDuplicates(word5));

        String word6= "";
        System.out.println("removeDuplicates :" + removeDuplicates(word6));

        System.out.println("[" + removeDuplicates("") + "]"); // []

        //practice

        int[] checkDup3 = {1, 2, 3};
        System.out.println("containsDuplicate :" + containsDuplicate(checkDup3) );


        int[] checkDup4 = {};
        System.out.println("containsDuplicate :" + containsDuplicate(checkDup4) );

    }

    // Time: O(n), Space: O(n)
    private static boolean containsDuplicate(int[] nums) {
        Set<Integer>numsSet = new HashSet<>();
        for (int n : nums){
            if(!numsSet.add(n)){
                return true;
            }
        }
        return false;
    }

    // Time: O(n), Space: O(n)
    private static String removeDuplicates(String word) {
        StringBuilder sb = new StringBuilder();
        Set<Character> uniqCharsSet = new HashSet<>();
        for (int i =0; i < word.length(); i++) {
            if (uniqCharsSet.add(word.charAt(i))){
                sb.append(word.charAt(i));
            }
        }
        return sb.toString();
    }

    // Time: O(n), Space: O(n)
    private static char firstRepeating(String word) {
        char firstRepeating = '_';
        Set<Character> letters = new HashSet<>();
        for (int i=0; i < word.length(); i++){
            if (!letters.add(word.charAt(i))){
                firstRepeating = word.charAt(i);
                break;
            }
        }
        return firstRepeating;
    }

    // Time: O(n), Space: O(n)
//    private static boolean containsDuplicate(int[] checkDup) {
//        Set<Integer> numSet = new HashSet<>();
//        for (int n : checkDup){
//             if (!numSet.add(n)){
//                 return true;
//             }
//        }
//         return false;
//    }

// Time: O(n), Space: O(n)
    private static char mostFrequent(String word) {
        Map<Character, Integer> count = new HashMap<>();

        for (int i = 0; i <word.length(); i++) {
            char c = word.charAt(i);
            count.put(c, count.getOrDefault(c,0)+1);
        }

        char best = '_';
        int max = 0;
        for (int i = 0; i <word.length(); i++) {
            char c = word.charAt(i);
            if (count.get(c)> max){
                max = count.get(c);
                best = c;
            }
        }
            return best;
    }
}
