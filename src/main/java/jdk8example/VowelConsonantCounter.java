package jdk8example;

import java.util.Arrays;
import java.util.List;

public class VowelConsonantCounter {
    public static void main(String[] args) {
        String input = "Hello World!";

        // Define vowels
        List<Character> vowels = Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U');

        // Count vowels
        long vowelCount = input.chars()
                .filter(ch -> vowels.contains((char) ch))
                .count();

        // Count consonants
        long consonantCount = input.chars()
                .filter(ch -> Character.isLetter(ch) && !vowels.contains((char) ch))
                .count();

        System.out.println("Vowels: " + vowelCount);
        System.out.println("Consonants: " + consonantCount);
    }
}

