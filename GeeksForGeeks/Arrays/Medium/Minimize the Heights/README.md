# Minimize the Heights

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/minimize-the-heights3351/1)

## Solved On
19 Dec 2026 at 06:31 pm

---

## Problem Description

<p><span style="font-size: 14pt;">Given an array <strong>arr[]</strong> representing the heights of n towers and a positive integer <strong>k</strong>. For each tower, perform exactly one of the following operations exactly once:</span></p><ul><li><span style="font-size: 14pt;">Increase its height by k, or</span></li><li><span style="font-size: 14pt;">Decrease its height by k.</span></li></ul><p><span style="font-size: 14pt;">After performing the operation on every tower, the height of any tower must not become negative.</span></p><p><span style="font-size: 14pt;">Return the minimum possible difference between the heights of the tallest and the shortest towers after modifying all the towers.</span><span style="font-size: 18px;"><br></span></p><p><span style="font-size: 18px;"><strong>Examples :</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>k = 2, arr[] = [1, 5, 8, 10]
<strong>Output: </strong>5
<strong>Explanation: </strong>The array can be modified as [1+k, 5-k, 8-k, 10-k] = [3, 3, 6, 8]. The difference between the largest and the smallest is 8-3 = 5.
</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>k = 3, arr[] = [3, 9, 12, 16, 20]
<strong>Output: </strong>11
<strong>Explanation: </strong>The array can be modified as [</span><span style="font-size: 18px;">3+k, 9+k, 12-k, 16-k, 20-k] = [6, 12, 9, 13, 17]. The difference between the largest and the smallest is 17-6 = 11.&nbsp;
</span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
