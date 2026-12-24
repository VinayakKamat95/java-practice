package org.example;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
////        //1. Looping through a word
////        String word = "login";
////        for (int i = 0; i <= word.length(); i++) {
////            System.out.println(i + " " + word.charAt(i));
////        }
//
////        //2. == or equals()
////        String a = new String("test");
////        String b = new String("test");
////        System.out.println(a == b);      // false: two different objects
////        System.out.println(a.equals(b)); // true: same text
//
        Map<Character, Integer> counts = new HashMap<>();
        counts.put('s', 1);
        counts.put('s', 2);                             // replaces 1
        System.out.println(counts.get('s'));            // 2
        System.out.println(counts.get('z'));            // null
        System.out.println(counts.getOrDefault('z', 0)); // 0

        System.out.println("countVowels = " + countVowels("automation"));
        System.out.println("countVowels = " + countVowels("AUTO"));

        System.out.println("mostFrequent = " + mostFrequent("success"));
        System.out.println("mostFrequent = " + mostFrequent("banana"));
        System.out.println("mostFrequent = " + mostFrequent("aabb"));


        System.out.println("firstNonRepeating = " + firstNonRepeating("aabb"));
        System.out.println("firstNonRepeating = " + firstNonRepeating(""));
        System.out.println("firstNonRepeating = " + firstNonRepeating("a"));
        System.out.println("firstNonRepeating = " + firstNonRepeating("abc"));

        Map<Employee, String> map = new HashMap<>();
        map.put(new Employee(101), "Ravi");
        System.out.println(map.get(new Employee(101)));
        map.put(new Employee(101), "Amit");
        System.out.println(map.size());

    }

//        1. Count the vowels: countVowels("automation") → 6
//        Hint: use one loop and one int count. You don't need a map.
    public static int countVowels(String word) {
        word = word.toLowerCase();
        int count = 0;
        for(int i = 0; i < word.length(); i++){
            if (word.charAt(i)== 'a' || word.charAt(i)== 'e' || word.charAt(i)== 'i' ||
                    word.charAt(i)== 'o' || word.charAt(i)== 'u'  ){
                count ++;
            }
        }
        return count;
    }

//    2. Find the most frequent letter: mostFrequent("success") → s
//    Hint: pass 1 is the same as before. In pass 2, keep track of the highest count so far and the letter it belongs to.

    public static char mostFrequent(String word) {
        Map<Character, Integer> counts = new HashMap<>();

        // Pass 1: count every letter
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        // Pass 2: remember the best so far
        char best = '_';
        int max = 0;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (counts.get(c) > max) {
                max = counts.get(c);
                best = c;
            }
        }
        return best;
    }

    public static char firstNonRepeating(String word) {
        Map<Character, Integer> counts = new HashMap<>();

        // Pass 1: count every letter
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        // Pass 2: remember the min so far
        char less = '_';
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (counts.get(c) == 1) {
                counts.get(c);
                less = c;
                break;
            }
        }
        return less;
    }

    static class Employee {
        int id;
        Employee(int id) { this.id = id; }

        @Override
        public boolean equals(Object o) {
            return o instanceof Employee && ((Employee) o).id == id;
        }

         @Override
         public int hashCode() { return Integer.hashCode(id); }
    }

}