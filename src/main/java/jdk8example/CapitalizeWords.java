package jdk8example;

import java.util.Arrays;
import java.util.stream.Collectors;

public class CapitalizeWords {
    public static void main(String[] args) {
        String input = "java 8 capitalize the first letter of each word";
        
        String result = Arrays.stream(input.split("\\s+"))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
        
        System.out.println(result);
    }
}
