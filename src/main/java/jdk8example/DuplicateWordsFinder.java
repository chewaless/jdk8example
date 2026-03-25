package jdk8example;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateWordsFinder {
    public static void main(String[] args) {
        String input = "This is a test. This test is simple.";

        // Normalize the string (convert to lowercase and remove punctuation)
        String[] words = input.toLowerCase().replaceAll("[^a-zA-Z ]", "").split("\\s+");

        // Use Streams to find duplicate words
        Map<String, Long> wordCounts = Arrays.stream(words)
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));

        // Filter and display duplicate words
        wordCounts.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }
}

