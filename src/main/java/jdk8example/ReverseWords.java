package jdk8example;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseWords {
    public static void main(String[] args) {
        String input = "Java 8 makes coding fun";
        
        // Reverse each word
        String result = Arrays.stream(input.split(" "))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
        
        System.out.println("Original String: " + input);
        System.out.println("Reversed Words: " + result);
    }
}

