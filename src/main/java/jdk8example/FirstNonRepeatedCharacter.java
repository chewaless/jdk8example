package jdk8example;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String input = "swiss";

        // method 1
        Optional<Object> result = input.chars()
            .mapToObj(c -> (char) c)
            .collect(LinkedHashMap::new, 
                     (map, c) -> map.put(c, map.getOrDefault(c, 0)), 
                     Map::putAll)
            .entrySet()
            .stream()
            .filter(entry -> (int)entry.getValue() == 1)
            .map(Map.Entry::getKey)
            .findFirst();

        System.out.println(result.orElse(null)); // Output: w
     // method 2   
        
        Map<Character, Long> characterCountMap = input.chars()
                .mapToObj(c -> (char) c)  // Convert int stream to character stream
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));  // Use LinkedHashMap to maintain order

            // Step 3: Find the first character with a count of 1
            Optional<Character> firstNonRepeatedChar = characterCountMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();

            // Step 4: Display the result
            if (firstNonRepeatedChar.isPresent()) {
                System.out.println("First non-repeated character: " + firstNonRepeatedChar.get());
            } else {
                System.out.println("No non-repeated character found.");
            }
        
    }
}

