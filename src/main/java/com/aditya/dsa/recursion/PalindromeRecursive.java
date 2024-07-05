package com.aditya.dsa.recursion;

/**
 * Check if a string is a palindrome using recursion — no loops.
 * Two pointers moving inward from both ends.
 * Time: O(n) | Space: O(n) stack
 */
public class PalindromeRecursive {

    public boolean isPalindrome(String s) {
        return check(s, 0, s.length() - 1);
    }

    private boolean check(String s, int left, int right) {
        // Base case: pointers crossed — palindrome confirmed
        if (left >= right) return true;

        // Mismatch found — not a palindrome
        if (s.charAt(left) != s.charAt(right)) return false;

        // Check inner substring
        return check(s, left + 1, right - 1);
    }

    public static void main(String[] args) {
        PalindromeRecursive solution = new PalindromeRecursive();
        System.out.println(solution.isPalindrome("racecar")); // true
        System.out.println(solution.isPalindrome("hello"));   // false
        System.out.println(solution.isPalindrome("madam"));   // true
    }
}
