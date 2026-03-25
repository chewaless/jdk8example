package jdk8example;

import java.util.ArrayList;
import java.util.List;

public class StringPermutations {
    public static void main(String[] args) {
        String str = "ABC";
        List<String> permutations = new ArrayList<>();
        findPermutations(str, "", permutations);

        System.out.println("Permutations of the string are:");
        permutations.forEach(System.out::println);
    }

    private static void findPermutations(String str, String prefix, List<String> result) {
        if (str.isEmpty()) {
            result.add(prefix);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            String remaining = str.substring(0, i) + str.substring(i + 1);
            findPermutations(remaining, prefix + currentChar, result);
        }
    }
}
