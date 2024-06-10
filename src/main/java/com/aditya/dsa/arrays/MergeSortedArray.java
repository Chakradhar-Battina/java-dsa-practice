package com.aditya.dsa.arrays;

/**
 * LeetCode 88 - Merge Sorted Array
 * Merge nums2 into nums1 in-place. Work backward from the end to avoid overwriting.
 * Time: O(m+n) | Space: O(1)
 */
public class MergeSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;
        int p2 = n - 1;
        int p = m + n - 1;

        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p--] = nums1[p1--];
            } else {
                nums1[p--] = nums2[p2--];
            }
        }

        // Copy remaining elements from nums2
        while (p2 >= 0) {
            nums1[p--] = nums2[p2--];
        }
    }

    public static void main(String[] args) {
        MergeSortedArray solution = new MergeSortedArray();
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        solution.merge(nums1, 3, new int[]{2, 5, 6}, 3);
        for (int n : nums1) System.out.print(n + " "); // 1 2 2 3 5 6
    }
}
