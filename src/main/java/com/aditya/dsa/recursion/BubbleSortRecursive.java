package com.aditya.dsa.recursion;

/**
 * Sort array using recursion — no loops allowed.
 * Uses bubble sort logic implemented purely with recursion.
 * Time: O(n²) | Space: O(n) stack
 */
public class BubbleSortRecursive {

    public void sort(int[] arr) {
        helper(arr, arr.length, 0);
    }

    private void helper(int[] arr, int n, int i) {
        // Base case: single element is already sorted
        if (n == 1) return;

        // Completed one pass — reduce size and restart
        if (i == n - 1) {
            helper(arr, n - 1, 0);
            return;
        }

        // Compare adjacent elements and swap if needed
        if (arr[i] > arr[i + 1]) {
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }

        // Move to next position (recursion replaces loop)
        helper(arr, n, i + 1);
    }

    public static void main(String[] args) {
        BubbleSortRecursive solution = new BubbleSortRecursive();
        int[] arr = {5, 3, 8, 1, 2};
        solution.sort(arr);
        for (int n : arr) System.out.print(n + " "); // 1 2 3 5 8
    }
}
