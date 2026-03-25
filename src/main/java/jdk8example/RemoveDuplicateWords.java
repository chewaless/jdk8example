package jdk8example;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.stream.Collectors;

public class RemoveDuplicateWords {
    public static void main(String[] args) {
        String input = "Java is great and Java is powerful"; 
        
        // Using Streams to remove duplicate words
        String result = Arrays.stream(input.split("\\s+"))
                              .distinct()
                              .collect(Collectors.joining(" "));
        
        System.out.println("Original String: " + input);
        System.out.println("String after removing duplicates: " + result);
    }
}

