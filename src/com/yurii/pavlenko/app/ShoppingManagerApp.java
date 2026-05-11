package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Application for cleaning up a shopping list by removing duplicate entries.
 */
public class ShoppingManagerApp {

    public static void main(String[] args) {
        // Initial list with duplicates
        List<String> rawList = new ArrayList<>();
        rawList.add("apple");
        rawList.add("pear");
        rawList.add("apple");
        rawList.add("plum");
        rawList.add("pear");

        // Use a Set to remove duplicates.
        // By passing the list to the HashSet constructor,
        // Java automatically filters out all non-unique elements.
        Set<String> uniqueItems = new HashSet<>(rawList);

        // Print the final set of unique items
        System.out.println(uniqueItems);
    }
}