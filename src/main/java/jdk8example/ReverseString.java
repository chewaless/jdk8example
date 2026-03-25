package jdk8example;

import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ReverseString {
    public static void main(String[] args) {
        String input = "Hello World";

        // Method 1
        
        // Reverse using Streams
        String reversed = IntStream.range(0, input.length())
                                   .mapToObj(i -> input.charAt(input.length() - 1 - i))
                                   .map(String::valueOf)
                                   .collect(Collectors.joining());

        System.out.println("Reversed String: " + reversed);
        
     // Method 2   
        
     // sample string
        String str = "quick brown fox jumps over lazy dog";
 
 
        // reverse a String using Java 8
        String reverseStr = Stream.of(str)
                .map(string -> new StringBuilder(string).reverse())
                .collect(Collectors.joining());
 
 
        // print both strings to console
        System.out.println("Original String = " + str);
        System.out.println("Reversed String = " + reverseStr);
 
 
        // print both string length to console
        System.out.println("\n\nOriginal String length = " + str.length());
        System.out.println("Reversed String length = " + reverseStr.length());
        
    }
}

