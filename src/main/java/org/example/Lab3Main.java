package org.example;

import java.util.Arrays;
import java.util.Comparator;

public class Lab3Main {

    public static void main(String[] args) {
        Clothing[] wardrobe = {
                new Clothing("T-Shirt", "Nike", "L", "Black", 35.0),
                new Clothing("Jeans", "Levis", "32/34", "Blue", 60.0),
                new Clothing("Jacket", "Adidas", "M", "White", 120.0),
                new Clothing("T-Shirt", "Nike", "M", "Red", 45.0),
                new Clothing("Sneakers", "Puma", "42", "Green", 80.0),
                new Clothing("Cap", "Adidas", "OneSize", "Black", 25.0)
        };

        System.out.println("--- Original Array ---");
        for (Clothing c : wardrobe) {
            System.out.println(c);
        }

        Arrays.sort(wardrobe, Comparator
                .comparing(Clothing::getBrand)
                .thenComparing(Comparator.comparingDouble(Clothing::getPrice).reversed())
        );

        System.out.println("\n--- Sorted Array (Brand ASC, Price DESC) ---");
        for (Clothing c : wardrobe) {
            System.out.println(c);
        }

        Clothing target = new Clothing("Jacket", "Adidas", "M", "White", 120.0);
        System.out.println("\n--- Searching for target: " + target + " ---");

        boolean found = false;
        for (Clothing item : wardrobe) {
            if (item.equals(target)) {
                System.out.println("Object found in array: " + item);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Object not found.");
        }
    }
}