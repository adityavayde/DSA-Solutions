# Graph Diameter

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/diameter-of-a-graph/1)

## Solved On
11 Dec 2026 at 08:06 am

---

## Problem Description

<p><span style="font-size: 14pt;">Given an undirected connected graph with V vertices numbered from <strong>0</strong> to <strong>V - 1</strong>, represented as an adjacency list <strong>adj[][]</strong>, where adj[u] contains all vertices directly connected to vertex u.</span></p><p><span style="font-size: 14pt;">Find the diameter of the graph. D</span><span style="font-size: 14pt;">iameter of a graph is the number of edges in the longest path between any two vertices in the graph.</span></p><p><span style="font-size: 14pt;"><span style="font-size: 18.6667px;"><strong>Note:</strong> The graph does not contain any cycles.</span></span></p><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong style="font-size: 14pt;">Input: </strong><span style="font-size: 18.6667px;">adj[][] = [[1, 4], [0, 3, 2], [1, 5], [1], [0], [2]]</span><span style="font-size: 14pt;"><br>    <img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/913862/Web/Other/blobid0_1761654981.jpg" width="241" height="191"><br></span><strong style="font-size: 14pt;">Output: </strong><span style="font-size: 14pt;">4</span><strong style="font-size: 14pt;">
Explanation: </strong><span style="font-size: 14pt;">The longest path in the graph is from vertices 4 to vertices 5 (4 -&gt; 0 -&gt; 1 -&gt; 2 -&gt; 5).</span><strong style="font-size: 14pt;"><br></strong></span></pre><pre><span style="font-size: 14pt;"><strong style="font-size: 14pt;">Input: </strong><span style="font-size: 18.6667px;">adj[][] = [[2, 4, 3], [3, 6], [0], [0, 1, 5], [0], [3], [1]]</span><span style="font-size: 14pt;"><br>    <img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/913862/Web/Other/blobid1_1761654988.jpg" width="325" height="152"><br></span><strong style="font-size: 14pt;">Output: </strong><span style="font-size: 14pt;">4<br></span><strong style="font-size: 14pt;">Explanation: </strong><span style="font-size: 14pt;">The longest path in the graph is from vertices 2 to vertices 6 (2 -&gt; 0 -&gt; 3 -&gt; 1 -&gt; 6).</span></span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
