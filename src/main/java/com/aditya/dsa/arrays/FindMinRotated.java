package com.aditya.dsa.arrays;

/**
 * LeetCode 153 - Find Minimum in Rotated Sorted Array
 * Binary search: if nums[mid] > nums[right], min is in right half.
 * Time: O(log n) | Space: O(1)
 */
public class FindMinRotated {

    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                // Min is in right half
                left = mid + 1;
            } else {
                // Min is in left half (including mid)
                right = mid;
            }
        }

        return nums[left];
    }

    public static void main(String[] args) {
        FindMinRotated solution = new FindMinRotated();
        System.out.println(solution.findMin(new int[]{3, 4, 5, 1, 2})); // 1
        System.out.println(solution.findMin(new int[]{4, 5, 6, 7, 0, 1, 2})); // 0
        System.out.println(solution.findMin(new int[]{11, 13, 15, 17})); // 11
    }
}
