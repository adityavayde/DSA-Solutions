# Minimum Edges Between Two Vertices

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/minimum-number-of-edges-between-two-vertices/1)

## Solved On
29 Nov 2026 at 02:25 pm

---

## Problem Description

<p class="MsoNormal"><span style="font-size: 14pt;">Given an undirected graph represented by an adjacency list <strong>adj[][] </strong>and two vertices <strong>u</strong> and <strong>v</strong>, find the minimum number of edges in a path from vertex u to vertex v. </span></p><p class="MsoNormal"><span style="font-size: 14pt;">If no path exists between the two vertices, return -1.</span></p><p class="MsoNormal"><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input:</strong> adj[][] = [[1], [0, 2], [1, 3], [2, 4, 5], [3, 5], [4, 3]], u = 2, v = 5<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/problem_desc/Web/Other/blobid0_1761561434.webp" width="277" height="153"><br><strong style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;">Output: </strong><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;">2</span><br><strong>Explanation: </strong>The path between vertex 2 and vertex 5: 2 -&gt; 3 -&gt; 5, has 2 edges.<strong><br></strong></span></pre><pre><span style="font-size: 14pt;"><strong>Input: </strong>adj[][] = [[2, 3], [2], [1, 0], [0], [5], [4]], u = 1, v = 5<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/problem_desc/Web/Other/blobid1_1761561457.webp" width="282" height="196"></span><br><span style="font-size: 14pt;"><strong>Output: </strong>-1
<strong>Explanation: </strong>There is no path between the two vertices.</span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
