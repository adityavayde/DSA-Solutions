# Original Array from Prefix Sums

<div align="left">

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-10B981?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/original-array-from-prefix-sums/1)

## Solved On
21 Dec 2026 at 07:19 pm

---

## Problem Description

<p data-pm-slice="1 1 []"><span style="font-size: 14pt;">Given an array <strong>presum[]</strong> representing the prefix sums of an original array, reconstruct and return the original array.</span></p><p><span style="font-size: 14pt;">The prefix sum at index i represents the sum of all elements from index 0 to i in the original array.</span></p><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input: </strong>presum[] = [5, 7, 10, 11, 18]<br><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;"><strong>Output:</strong>  [5, 2, 3, 1, 7]<br></span><span style="font-family: -apple-system, BlinkMacSystemFont, Segoe UI, Roboto, Oxygen, Ubuntu, Cantarell, Open Sans, Helvetica Neue, sans-serif;"><strong>Explanation: </strong> The given presum array </span></span><span style="font-size: 14pt;">[5, 7, 10, 11, 18]</span><span style="font-size: 14pt;"><span style="font-family: -apple-system, BlinkMacSystemFont, Segoe UI, Roboto, Oxygen, Ubuntu, Cantarell, Open Sans, Helvetica Neue, sans-serif;"> is sum of prefixes of </span></span><span style="font-size: 14pt;"><span style="font-size: 14pt;"><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;"> [5, 2, 3, 1, 7] <br></span></span></span><span style="font-size: 14pt;">Prefix sum array for the output array can be validated as</span><span style="font-size: 14pt;"> {5, 5+2, 5+2+3, 5+2+3+1, 5+2+3+1+7} = {5, 7, 10, 11, 18}</span></pre><pre><span style="font-size: 14pt;"><span style="font-family: -apple-system, system-ui, Segoe UI, Roboto, Oxygen, Ubuntu, Cantarell, Open Sans, Helvetica Neue, sans-serif;"><strong>Input: </strong>presum[] = [45, 57, 63, 78, 89, 97]<strong><br>Output:  </strong>[45, 12, 6, 15, 11, 8]<strong><br>Explanation: </strong></span></span><span style="font-size: 14pt;"><span style="font-family: -apple-system, BlinkMacSystemFont, Segoe UI, Roboto, Oxygen, Ubuntu, Cantarell, Open Sans, Helvetica Neue, sans-serif;">The given presum array </span></span><span style="font-size: 14pt;">[</span><span style="font-size: 14pt;"><span style="font-family: -apple-system, system-ui, Segoe UI, Roboto, Oxygen, Ubuntu, Cantarell, Open Sans, Helvetica Neue, sans-serif;">45, 57, 63, 78, 89, 97</span></span><span style="font-size: 14pt;">]</span><span style="font-size: 14pt;"><span style="font-family: -apple-system, BlinkMacSystemFont, Segoe UI, Roboto, Oxygen, Ubuntu, Cantarell, Open Sans, Helvetica Neue, sans-serif;"> is sum of prefixes of </span></span><span style="font-size: 14pt;"><span style="font-size: 14pt;"><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;"> [</span></span></span><span style="font-size: 14pt;"><span style="font-family: -apple-system, system-ui, Segoe UI, Roboto, Oxygen, Ubuntu, Cantarell, Open Sans, Helvetica Neue, sans-serif;">45, 12, 6, 15, 11, 8]. <br></span></span><span style="font-size: 14pt;">Prefix sum array for the output array can be validated as {45, 45+12, 45+12+6, </span><span style="font-size: 14pt;">45+12+6+15</span><span style="font-size: 14pt;">, </span><span style="font-size: 14pt;">45+12+6+15+11, </span><span style="font-size: 14pt;">45+12+6+15+11+8</span><span style="font-size: 14pt;">} = </span><span style="font-size: 14pt;"><span style="font-family: -apple-system, system-ui, Segoe UI, Roboto, Oxygen, Ubuntu, Cantarell, Open Sans, Helvetica Neue, sans-serif;"> [45, 57, 63, 78, 89, 97]</span></span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
