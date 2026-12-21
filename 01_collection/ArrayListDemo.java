/*
 * Problem: Basic ArrayList operations in Java (Collections Framework)
 * Topic: Java Collections
 * Approach: Demonstrate add, get, set, remove, contains, sorting, and iteration
 * Time Complexity: O(1) for get/set/amortized add, O(n) for remove/contains, O(n log n) for sort
 * Space Complexity: O(n)
 */

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();

        // 1. Add elements
        nums.add(30);
        nums.add(10);
        nums.add(50);
        nums.add(20);
        nums.add(1, 40); // index 1 par 40 insert hoga
        System.out.println("Initial list: " + nums);

        // 2. Access & update
        System.out.println("Element at index 2: " + nums.get(2));
        nums.set(0, 35); // index 0 ki value update
        System.out.println("After updating index 0: " + nums);

        // 3. Remove element (Integer.valueOf lagana zaroori hai taaki value delete ho, index nahi)
        nums.remove(Integer.valueOf(50));
        System.out.println("After removing 50: " + nums);

        // 4. Size & search
        System.out.println("Size: " + nums.size());
        System.out.println("Contains 20? " + nums.contains(20));

        // 5. Sort
        Collections.sort(nums);
        System.out.println("Sorted list: " + nums);

        // 6. Loop through list
        System.out.print("Loop output: ");
        for (int n : nums) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}