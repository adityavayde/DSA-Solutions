# Longest Cycle in Special Graph

<div align="left">

![Difficulty: Hard](https://img.shields.io/badge/Difficulty-Hard-EF4444?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Hard

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1)

## Solved On
13 Dec 2026 at 11:51 am

---

## Problem Description

<p>Given a directed special graph where each vertex has at most one outgoing edge, find the length of the longest cycle in the graph.&nbsp; The graph is given as adjacency list <strong>adj[][]</strong>.</p><p>Return -1 if the graph contains no cycle.</p><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input:</strong> adj[][] = [[5], [0], [4], [1], [6], [6], [3]]<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/problem_desc/Web/Other/blobid0_1761654225.webp" width="342" height="160"><br><strong>Output: </strong>5<strong>
Explanation: </strong>The longest cycle in the graph is: 0 -&gt; 5 -&gt; 6 -&gt; 3 -&gt; 1 -&gt; 0.The cycle contains 5 distinct vertices, so its length is 5.</span></pre><pre><span style="font-size: 14pt;"><strong style="font-size: 14pt;">Input: </strong><span style="font-size: 18.6667px;">adj[][] = [[1], [2], [3], [0], [1], [4], [2], [6]]</span><span style="font-size: 14pt;"><br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/problem_desc/Web/Other/blobid1_1761654282.webp" width="345" height="161"><br></span><strong style="font-size: 14pt;">Output: </strong><span style="font-size: 14pt;">4<br></span><strong style="font-size: 14pt;">Explanation: </strong>The longest cycle in the graph is: 0 -&gt; 1 -&gt; 2 -&gt; 3 -&gt; 0. Therefore, the longest cycle has length 4.</span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
