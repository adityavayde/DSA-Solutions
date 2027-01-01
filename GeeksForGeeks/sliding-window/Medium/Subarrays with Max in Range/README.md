# Subarrays with Max in Range

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/number-of-subarrays-with-maximum-values-in-given-range5949/1)

## Solved On
02 Jan 2027 at 01:31 am

---

## Problem Description

<p data-pm-slice="1 1 []"><span style="font-size: 14pt;">Given an integer array <strong>arr[]</strong> and two integers <strong>l</strong> and <strong>r</strong>, find the number of subarrays whose maximum element lies in the range [l, r] (inclusive).</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [1, 2, 3, 4, 5], l = 2, r = 5<strong>
Output: </strong>14<strong>
Explanation: </strong>Valid subarrays are: [2], [3], [4], [5], [1, 2], [2, 3], [3, 4], [4, 5], [1, 2, 3], [2, 3, 4], [3, 4, 5], [1, 2, 3, 4], [2, 3, 4, 5], [1, 2, 3, 4, 5].</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [3, 1, 6, 4], l = 3, r = 6<strong>
Output: </strong>9<strong>
Explanation: </strong>Valid subarrays are: [3], [6], [4], [3, 1], [1, 6], [6, 4], [3, 1, 6], [1, 6, 4], [3, 1, 6, 4].</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [1, 2, 3, 4], l = 5, r = 7<strong>
Output: </strong>0<strong>
Explanation:</strong> There is no subarray where the maximum is at least 5 and at most 7.</span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
