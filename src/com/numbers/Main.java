// Java program to find numbers dividable by 3

package com.numbers;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

// Main method
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating TreeSet with integers
        Set<Integer> set = new TreeSet<>();

        // Adding unic numbers to set
        for (int index = 0; index < 16; index++) {
            set.add(index);
        }

        // Checking if numbers are dividable by 3
        Iterator iterator = set.iterator();

            // Checking if set has next element
            while (iterator.hasNext() ) {

                // Creating variable with element
                int number = (int)iterator.next();

                // Condition
                if (number % 3 == 0) {

                    // Printing result to console
                    System.out.println(number + " is dividable by 3.");
                    
                } else {

                    // Printing result to console
                    System.out.println(number + " is not dividable by 3.");
                    
                }

        }
    }
}
