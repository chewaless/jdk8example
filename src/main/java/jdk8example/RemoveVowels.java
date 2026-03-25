package jdk8example;

import java.util.stream.Collectors;

public class RemoveVowels {
    public static void main(String[] args) {
        String input = "Welcome to Java 8!";
        String result = input.chars()
                             .mapToObj(c -> (char) c)
                             .filter(c -> !"AEIOUaeiou".contains(c.toString()))
                             .map(String::valueOf)
                             .collect(Collectors.joining());
        System.out.println(result); // Output: Wlcm t Jv 8!
    }
}
