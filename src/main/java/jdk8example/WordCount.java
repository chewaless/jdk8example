package jdk8example;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordCount {
    public static void main(String[] args) {
        String sentence = "Java is robust and Java is fun";

        // Split the sentence into words and count occurrences   -- Method 1
        Map<String, Long> wordCount = Arrays.stream(sentence.split("\\s+"))
                .map(String::toLowerCase) // Convert to lowercase for case-insensitive counting
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));

        // Print the result
        wordCount.forEach((word, count) -> System.out.println(word + ": " + count));
        
        // -- Method 2
        
        Map<String, Long> count1 = Arrays.stream(sentence.split("\\s+"))
        		  .map(String::toLowerCase) // Convert to lowercase for case-insensitive counting
        		  .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        
        count1.forEach((word1, count) -> System.out.println(word1 + ": " + count));
    }
}
