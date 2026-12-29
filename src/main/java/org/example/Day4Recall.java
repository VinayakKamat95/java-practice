package org.example;

public class Day4Recall {
    public static void main(String[] args) {
        String word = "login";
        System.out.println("reverseWord : " + reverseWord(word));
    }

    // Time: O(n), Space: O(n)
    private static String reverseWord(String word) {
        char [] reverseWord = word.toCharArray();
        int left = 0;
        int right = word.length()-1;
        while (left < right){
            char temp = reverseWord[left];
            reverseWord[left] = reverseWord[right];
            reverseWord[right] = temp;
            left ++;
            right --;
        }
        return new String(reverseWord);
    }
}
