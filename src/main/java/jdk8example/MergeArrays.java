package jdk8example;

import java.util.Arrays;
import java.util.stream.Stream;

public class MergeArrays {
    public static void main(String[] args) {
        String[] array1 = {"A", "B", "C"};
        String[] array2 = {"D", "E", "F"};

        String[] mergedArray = Stream.concat(Stream.of(array1), Stream.of(array2))
                                     .toArray(String[]::new);

        for (String str : mergedArray) {
            System.out.print(str + " ");
        }
        
        
     // String[] array 1
     		String[] names1 = {
     				"Balazs",
     				"Vikrant",
     				"Mohasin",
     				"Ahmed"
     		};


     		// print 1st String[] Array to console
     		System.out.println("String[] Array 1 - \n" + Arrays.toString(names1));


     		// String[] array 1
     		String[] names2 = {
     				"Vihar",
     				"Balazs",
     				"Roshan",
     				"Vikrant"
     		};


     		// print 2nd String[] Array to console
     		System.out.println("\nString[] Array 2 - \n" + Arrays.toString(names2));


     		// Merge or Concatenate 2 Arrays using Stream.of()
     		String[] mergedNames = Stream
     				.of(names1, names2) // merging
     				.flatMap(Stream::of) // flattening
     				.toArray(String[]::new); // converting to Array


     		// print merged String[] Array to console
     		System.out.println("\nAfter merging both String[] Arrays - \n" 
     				+ Arrays.toString(mergedNames));
        
    }
}
