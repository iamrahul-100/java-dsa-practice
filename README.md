# Java & DSA Practice

A structured repository documenting my daily **Data Structures & Algorithms (DSA)** and **Java Collections** practice for technical placements and software/QA engineering roles.

- **Name:** Rahul Singh Bora
- **Language:** Java (OpenJDK)
- **Editor:** VS Code (Extension Pack for Java)
- **Profiles:** [LinkedIn](https://linkedin.com/in/your-username) | [LeetCode](https://leetcode.com/your-username) | [GeeksforGeeks](https://www.geeksforgeeks.org/user/your-username)

---

## Goal

Build strong problem-solving fundamentals, clean coding habits, and interview readiness over the next 4–5 months (targeting ~120–130 core problems across major placement patterns).

---

## Repository Structure

```text
java-dsa-practice/
├── README.md
├── 00-java-basics/             # Loops, patterns, functions, basic logic
├── 01-collections/             # ArrayList, HashMap, HashSet, Stack, Queue, Comparator
├── 02-arrays-and-hashing/      # Traversal, prefix sum, frequency maps
├── 03-strings/                 # StringBuilder, anagrams, palindromes
├── 04-two-pointers-window/     # Two pointers & sliding window patterns
├── 05-sorting-binary-search/   # Sorting algorithms & binary search on answers
├── 06-recursion-backtracking/  # Base cases, recursion trees, subsets
├── 07-linked-list/             # Reversal, fast/slow pointers, merging
├── 08-stack-and-queue/         # Valid parentheses, monotonic stack, Deque/BFS basics
├── 09-trees-and-bst/           # Traversals, height, LCA, BST operations
└── 10-graphs-and-dp-basics/    # Bonus: BFS/DFS & introductory 1D DP
```

---

## Topic Progress Tracker

Update status manually: `⬜ Not Started` | `🟡 In Progress` | `✅ Completed`

| # | Topic | Folder | Status | Solved / Target | Focus / Key Patterns |
| :-: | :--- | :--- | :---: | :---: | :--- |
| 00 | Java Basics & Patterns | `00-java-basics/` | 🟡 In Progress | 0 / 10 | Loops, conditionals, methods |
| 01 | Java Collections Framework | `01-collections/` | 🟡 In Progress | 0 / 10 | `ArrayList`, `HashMap`, `HashSet`, `Comparator`, `PriorityQueue` |
| 02 | Arrays & Hashing | `02-arrays-and-hashing/` | ⬜ Not Started | 0 / 20 | Frequency map, Kadane's, prefix sum |
| 03 | Strings | `03-strings/` | ⬜ Not Started | 0 / 15 | `StringBuilder`, frequency array, parsing |
| 04 | Two Pointers & Sliding Window | `04-two-pointers-window/` | ⬜ Not Started | 0 / 15 | Fixed/variable window, opposite pointers |
| 05 | Sorting & Binary Search | `05-sorting-binary-search/` | ⬜ Not Started | 0 / 10 | Binary search bounds, rotated array |
| 06 | Recursion & Backtracking | `06-recursion-backtracking/` | ⬜ Not Started | 0 / 10 | Base cases, recursion tree, subsets |
| 07 | Linked List | `07-linked-list/` | ⬜ Not Started | 0 / 10 | Dummy node, reverse, cycle detection |
| 08 | Stack & Queue | `08-stack-and-queue/` | ⬜ Not Started | 0 / 10 | LIFO/FIFO, `ArrayDeque`, next greater |
| 09 | Trees & BST (Basics) | `09-trees-and-bst/` | ⬜ Not Started | 0 / 10 | DFS/BFS traversals, depth, validation |
| 10 | Graphs & DP (Intro) | `10-graphs-and-dp-basics/` | ⬜ Not Started | 0 / 10 | Graph BFS/DFS, climbing stairs, basic 1D DP |
| | **Total** | | | **0 / 130** | |

---

## Problem & Mistake Log

Track only the problems you struggled with or want to revise before interviews (keep notes crisp—no long theory).

| Date | Problem | Topic | Difficulty | Time / Space | Key Takeaway / Mistake |
| :--- | :--- | :--- | :---: | :---: | :--- |
| 2026-12-21 | [Two Sum](https://leetcode.com/problems/two-sum/) *(sample)* | Arrays & Hashing | Easy | `O(n)` / `O(n)` | Check `target - num` in `HashMap` before inserting current index. |
| | | | | | |

---

## File Header Template

Keep this short comment block at the top of each `.java` file for quick revision:

```java
/*
 * Problem: <Problem + Link Name any if>
 * Topic: <e.g., Arrays & Hashing>
 * Approach: <1-2 line logic summary>
 * Time Complexity: O(...)
 * Space Complexity: O(...)
 */
```

---

## How to Run Locally

Make sure JDK is installed, then navigate to the topic folder and run:

```bash
cd 01-collections
javac ArrayListDemo.java
java ArrayListDemo
```

*(Note: Keep the filename and `public class` name identical.)*

---

## Learning Resources

- **Java Collections & DSA:** Engineering Digest (*Java Collections Framework* & *DSA Bootcamp 2026*)
- **Interview Patterns:** Striver's A2Z DSA (take U forward)
- **Practice Judges:** LeetCode & GeeksforGeeks
