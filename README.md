# Java DSA Practice

![Java](https://img.shields.io/badge/Java-17-007396?style=flat-square&logo=openjdk&logoColor=white)
![LeetCode](https://img.shields.io/badge/LeetCode-Solutions-FFA116?style=flat-square&logo=leetcode&logoColor=black)
![License](https://img.shields.io/badge/License-MIT-22c55e?style=flat-square)
![Started](https://img.shields.io/badge/Started-June%202024-f97316?style=flat-square)

A growing collection of Data Structures and Algorithms solutions in Java. Each solution includes time and space complexity analysis and a working `main()` method for quick testing.

---

## Problem Index

### Arrays
| Problem | Difficulty | Approach | File |
|---------|-----------|----------|------|
| Two Sum | Easy | HashMap one-pass | [TwoSum.java](src/main/java/com/aditya/dsa/arrays/TwoSum.java) |
| Contains Duplicate | Easy | HashSet | [ContainsDuplicate.java](src/main/java/com/aditya/dsa/arrays/ContainsDuplicate.java) |
| Merge Sorted Array | Easy | Two Pointers (backward) | [MergeSortedArray.java](src/main/java/com/aditya/dsa/arrays/MergeSortedArray.java) |
| Find Min in Rotated Array | Medium | Binary Search | [FindMinRotated.java](src/main/java/com/aditya/dsa/arrays/FindMinRotated.java) |

### Recursion
| Problem | Difficulty | Approach | File |
|---------|-----------|----------|------|
| Sort Array (no loops) | Medium | Recursive Bubble Sort | [BubbleSortRecursive.java](src/main/java/com/aditya/dsa/recursion/BubbleSortRecursive.java) |
| Palindrome Check | Easy | Two Pointers Recursive | [PalindromeRecursive.java](src/main/java/com/aditya/dsa/recursion/PalindromeRecursive.java) |

### Stack
| Problem | Difficulty | Approach | File |
|---------|-----------|----------|------|
| Valid Parentheses | Easy | Stack matching | [ValidParentheses.java](src/main/java/com/aditya/dsa/stack/ValidParentheses.java) |

### Dynamic Programming
| Problem | Difficulty | Approach | File |
|---------|-----------|----------|------|
| Maximum Subarray | Medium | Kadane's Algorithm | [MaxSubarrayKadane.java](src/main/java/com/aditya/dsa/dp/MaxSubarrayKadane.java) |

---

## Running a Solution

Each file has a `main()` method. Run directly:

```bash
# Compile
javac src/main/java/com/aditya/dsa/arrays/TwoSum.java

# Run
java -cp src/main/java com.aditya.dsa.arrays.TwoSum
```

---

## Complexity Cheatsheet

| Operation | Array | LinkedList | HashMap | Stack |
|-----------|-------|-----------|---------|-------|
| Access | O(1) | O(n) | O(1) | O(n) |
| Search | O(n) | O(n) | O(1) | O(n) |
| Insert | O(n) | O(1) | O(1) | O(1) |
| Delete | O(n) | O(1) | O(1) | O(1) |

---

## Project Structure

```
src/main/java/com/aditya/dsa/
├── arrays/
│   ├── TwoSum.java
│   ├── ContainsDuplicate.java
│   ├── MergeSortedArray.java
│   └── FindMinRotated.java
├── recursion/
│   ├── BubbleSortRecursive.java
│   └── PalindromeRecursive.java
├── stack/
│   └── ValidParentheses.java
└── dp/
    └── MaxSubarrayKadane.java
```

---

## Changelog

| Date | Added |
|------|-------|
| Aug 2024 | Added linked list and stack problems |
| Jul 2024 | Added recursion and sorting solutions |
| Jun 2024 | Initial commit — arrays and string problems |

---

## License

MIT License
