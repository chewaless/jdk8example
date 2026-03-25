package jdk8example;

import java.time.Year;

public class LeapYearCheck {
    public static void main(String[] args) {
        int year = 2024; // Replace with the year you want to check

        // Using Year.isLeap() method
        boolean isLeap = Year.of(year).isLeap();

        if (isLeap) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }
}

