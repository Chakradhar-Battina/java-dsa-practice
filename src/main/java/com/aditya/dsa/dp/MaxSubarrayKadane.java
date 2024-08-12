package com.aditya.dsa.dp;

/**
 * LeetCode 53 - Maximum Subarray (Kadane's Algorithm)
 * Find the contiguous subarray with the largest sum.
 * Time: O(n) | Space: O(1)
 */
public class MaxSubarrayKadane {

    public int maxSubArray(int[] nums) {
        int maxHere = nums[0];
        int maxSoFar = nums[0];
        int i = 1;

        while (i < nums.length) {
            // Either extend current subarray or start fresh
            maxHere = Math.max(nums[i], maxHere + nums[i]);
            maxSoFar = Math.max(maxSoFar, maxHere);
            i++;
        }

        return maxSoFar;
    }

    public static void main(String[] args) {
        MaxSubarrayKadane solution = new MaxSubarrayKadane();
        System.out.println(solution.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        System.out.println(solution.maxSubArray(new int[]{1}));                               // 1
        System.out.println(solution.maxSubArray(new int[]{5, 4, -1, 7, 8}));                 // 23
    }
}
