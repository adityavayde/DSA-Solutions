# 101262. Total Character Score

<div align="left">

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-10B981?style=for-the-badge)
![Platform: LeetCode](https://img.shields.io/badge/Platform-LeetCode-FFA116?style=for-the-badge&logo=leetcode&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)
![Runtime](https://img.shields.io/badge/Runtime-2%20ms-blue?style=for-the-badge)

</div>

## Difficulty: Easy

## Platform: LeetCode

## Problem Link
[View Problem](https://leetcode.com/problems/total-character-score/)

## Solved On
20 Dec 2026 at 09:13 am

---

## Problem Description

<p>You are given two strings <code>word</code> and <code>chars</code>, and an integer array <code>limits</code> of the same length as <code>chars</code>.</p>

<p>For each index <code>i</code>, the first <code>limits[i]</code> <strong>occurrences</strong> of <code>chars[i]</code> in <code>word</code> each earn 1 point.</p>

<p>Any further occurrences of <code>chars[i]</code> earn 0 points. Characters of <code>word</code> that are not in <code>chars</code> also earn 0 points.</p>

<p>Return the <strong>total score</strong> of <code>word</code>, which is the sum of the points earned by all its characters.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""></span></span><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">word = "aabbc", chars = "abc", limits = [2,1,3]</span></p>

<p><strong>Output:</strong> <span class="example-io">4</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>Both occurrences of <code>'a'</code> earn 1 point each.</li>
	<li>The first occurrence of <code>'b'</code> earns 1 point, and the second earns 0 points.</li>
	<li>The only occurrence of <code>'c'</code> earns 1 point.</li>
</ul>

<p>Therefore, the total score is <code>2 + 1 + 1 = 4</code>.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">word = "aba", chars = "abc", limits = [1,2,5]</span></p>

<p><strong>Output:</strong> <span class="example-io">2</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>The first occurrence of <code>'a'</code> earns 1 point, and the second earns 0 points.</li>
	<li>The only occurrence of <code>'b'</code> earns 1 point.</li>
	<li><code>'c'</code> does not appear in <code>word</code>, so it earns 0 points.</li>
</ul>

<p>Therefore, the total score is <code>1 + 1 + 0 = 2</code>.</p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">word = "leetcode", chars = "etc", limits = [2,1,2]</span></p>

<p><strong>Output:</strong> <span class="example-io">4</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>The first 2 occurrences of <code>'e'</code> earn 1 point each, and the third earns 0 points.</li>
	<li>The only occurrence of <code>'t'</code> earns 1 point.</li>
	<li>The only occurrence of <code>'c'</code> earns 1 point.</li>
	<li>The remaining characters (<code>'l'</code>, <code>'o'</code>, <code>'d'</code>) are not in <code>chars</code>, so they earn 0 points.</li>
</ul>

<p>Therefore, the total score is <code>2 + 1 + 1 = 4</code>.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= word.length &lt;= 100</code></li>
	<li><code>1 &lt;= chars.length == limits.length &lt;= 26</code></li>
	<li><code>1 &lt;= limits[i] &lt;= 100</code></li>
	<li><code>word</code> and <code>chars</code> consist of lowercase English letters.</li>
	<li>All characters in <code>chars</code> are unique.</li>
</ul>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java
- **Runtime:** 2 ms
- **Memory:** 46.1 MB

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
