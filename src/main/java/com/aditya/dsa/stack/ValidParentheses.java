package com.aditya.dsa.stack;

import java.util.Stack;

/**
 * LeetCode 20 - Valid Parentheses
 * Determine if bracket string is valid using a stack.
 * Time: O(n) | Space: O(n)
 */
public class ValidParentheses {

    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        int i = 0;

        while (i < s.length()) {
            char c = s.charAt(i++);

            // Push opening brackets
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
                continue;
            }

            // Closing bracket with empty stack — invalid
            if (stack.isEmpty()) return false;

            char top = stack.pop();
            if (c == ')' && top != '(') return false;
            if (c == '}' && top != '{') return false;
            if (c == ']' && top != '[') return false;
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidParentheses solution = new ValidParentheses();
        System.out.println(solution.isValid("()[]{}"));  // true
        System.out.println(solution.isValid("(]"));      // false
        System.out.println(solution.isValid("{[()]}"));  // true
    }
}
