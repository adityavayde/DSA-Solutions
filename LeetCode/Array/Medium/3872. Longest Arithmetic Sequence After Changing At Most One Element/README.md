# 3872. Longest Arithmetic Sequence After Changing At Most One Element

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: LeetCode](https://img.shields.io/badge/Platform-LeetCode-FFA116?style=for-the-badge&logo=leetcode&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)
![Runtime](https://img.shields.io/badge/Runtime-18%20ms-blue?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: LeetCode

## Problem Link
[View Problem](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)

## Solved On
17 Dec 2026 at 07:22 pm

---

## Problem Description

<p>You are given an integer array <code>nums</code>.</p>

<p>A <span data-keyword="subarray">subarray</span> is <strong>arithmetic</strong> if the difference between consecutive elements in the subarray is constant.</p>

<p>You can replace <strong>at most one</strong> element in <code>nums</code> with any <strong>integer</strong>. Then, you select an arithmetic subarray from <code>nums</code>.</p>

<p>Return an integer denoting the <strong>maximum</strong> length of the arithmetic subarray you can select.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [9,7,5,10,1]</span></p>

<p><strong>Output:</strong> <span class="example-io">5</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Replace <code>nums[3] = 10</code> with 3. The array becomes <code>[9, 7, 5, 3, 1]</code>.</li>
	<li>Select the subarray <code>[<u><strong>9, 7, 5, 3, 1</strong></u>]</code>, which is arithmetic because consecutive elements have a common difference of -2.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,2,6,7]</span></p>

<p><strong>Output:</strong> <span class="example-io">3</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Replace <code>nums[0] = 1</code> with -2. The array becomes <code>[-2, 2, 6, 7]</code>.</li>
	<li>Select the subarray <code>[<u><strong>-2, 2, 6</strong></u>, 7]</code>, which is arithmetic because consecutive elements have a common difference of 4.</li>
</ul>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>4 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= nums[i] &lt;= 10<sup>5</sup></code></li>
</ul>

---

## Solutions

### [solution2.java](./solution2.java)
- **Language:** Java
- **Runtime:** 18 ms
- **Memory:** 145.2 MB

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
