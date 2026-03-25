package jdk8example;

import java.util.Arrays;
import java.util.Comparator;

public class LongestWordFinder {
    public static void main(String[] args) {
        String sentence = "Java 8 introduced many useful features like streams and lambdas";

        // Split the sentence into words and find the longest word
        String longestWord = Arrays.stream(sentence.split(" "))
                                   .max(Comparator.comparingInt(String::length))
                                   .orElse("");

        System.out.println("The longest word is: " + longestWord);
        
        
    }
}
