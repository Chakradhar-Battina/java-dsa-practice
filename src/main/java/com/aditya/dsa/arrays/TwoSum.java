package com.aditya.dsa.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1 - Two Sum
 * Given an array of integers and a target, return indices of two numbers that add up to target.
 * Time: O(n) | Space: O(n)
 */
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int i = 0;
        while (i < nums.length) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i++);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        int[] result = solution.twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println("Result: [" + result[0] + ", " + result[1] + "]"); // [0, 1]
    }
}
