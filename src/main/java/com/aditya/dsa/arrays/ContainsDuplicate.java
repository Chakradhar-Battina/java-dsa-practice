package com.aditya.dsa.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 217 - Contains Duplicate
 * Return true if any value appears at least twice in the array.
 * Time: O(n) | Space: O(n)
 */
public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int i = 0;
        while (i < nums.length) {
            if (seen.contains(nums[i])) return true;
            seen.add(nums[i++]);
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicate solution = new ContainsDuplicate();
        System.out.println(solution.containsDuplicate(new int[]{1, 2, 3, 1})); // true
        System.out.println(solution.containsDuplicate(new int[]{1, 2, 3, 4})); // false
    }
}
