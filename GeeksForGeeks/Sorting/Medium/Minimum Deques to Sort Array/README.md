# Minimum Deques to Sort Array

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1)

## Solved On
26 Dec 2026 at 01:45 am

---

## Problem Description

<p data-pm-slice="1 1 []"><span style="font-size: 14pt;">Given an array <strong>arr[]</strong> of distinct integers, find the minimum number of deques required to arrange the elements in increasing order.</span></p><ul><li><span style="font-size: 14pt;">Process the elements from left to right. </span></li><li><span style="font-size: 14pt;">Each element must be inserted at either the front or the back of any existing deque, or into a new empty deque.</span></li><li><span style="font-size: 14pt;">Once inserted, an element cannot be moved or removed.</span></li><li><span style="font-size: 14pt;">After processing all elements, each deque must contain its elements in increasing order. </span></li><li><span style="font-size: 14pt;">The deques can be arranged in some order such that concatenating them gives the sorted array.</span></li></ul><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input:</strong> arr[] = [3, 6, 0, 9, 5, 4]</span><br><span style="font-size: 14pt;"><strong>Output:</strong> 2</span><br><span style="font-size: 14pt;"><strong>Explanation:</strong> After inserting 3, 6, 0, 9, deque holds [0, 3, 6, 9], and 5 cannot be inserted at either end while maintaining the increasing order. Hence, one deque is not enough. The elements can be arranged into two deques: [0, 3] and [4, 5, 6, 9]. Concatenating them forms a sorted array. Hence, the minimum number of deques required is 2.</span></pre><pre><span style="font-size: 14pt;"><strong>Input:</strong> arr[] = [50, 45, 55, 60, 65, 40, 70, 35, 30, 75]</span><br><span style="font-size: 14pt;"><strong>Output:</strong> 1</span><br><span style="font-size: 14pt;"><strong>Explanation:</strong> All elements can be inserted into a single deque to obtain [30, 35, 40, 45, 50, 55, 60, 65, 70, 75]. Hence, only one deque is required.</span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
