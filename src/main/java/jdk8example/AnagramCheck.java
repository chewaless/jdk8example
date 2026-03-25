package jdk8example;

import java.util.stream.Collectors;

public class AnagramCheck {
    public static boolean areAnagrams(String str1, String str2) {
        if (str1 == null || str2 == null || str1.length() != str2.length()) {
            return false;
        }

        return str1.chars()
                   .boxed()
                   .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                   .equals(
                       str2.chars()
                           .boxed()
                           .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                   );
    }

    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        if (areAnagrams(str1, str2)) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }
    }
}

