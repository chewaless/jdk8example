package jdk8example;

import java.util.*;
import java.util.stream.Collectors;

public class MaxOccurringChar {
    public static void main(String[] args) {
        String input = "java programming";

        // Convert the string to a stream of characters
        Optional<Map.Entry<Character, Long>> maxChar = input.chars()
                .mapToObj(c -> (char) c) // Convert int to char
                .filter(c -> !Character.isWhitespace(c)) // Ignore spaces
                .collect(Collectors.groupingBy(c -> c, Collectors.counting())) // Count occurrences
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue()); // Find max by value

        // Print the result
        maxChar.ifPresent(entry -> 
            System.out.println("Maximum occurring character: " + entry.getKey() + " with count: " + entry.getValue())
        );
    }
}
