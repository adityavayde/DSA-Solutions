# Minimum Height Roots

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/minimum-height-roots/1)

## Solved On
12 Dec 2026 at 11:05 am

---

## Problem Description

<p class="MsoNormal"><span style="font-size: 14pt;">Given an undirected graph with tree characteristics, consisting of <strong>V</strong> vertices numbered from <strong>0</strong> to<strong> V-1</strong>, represented by an adjacency list <strong>adj[][]</strong>, where adj[u] contains all vertices connected to vertex u.</span></p><p class="MsoNormal"><span style="font-size: 14pt;">Any vertex can be chosen as the root of the tree. Find all the vertices that, when chosen as the root, result in the minimum possible height of the tree.</span></p><p class="MsoNormal"><span style="font-size: 14pt;"><strong>Note:</strong> The height of a rooted tree is defined as the maximum number of edges on the path from the root to any leaf node.&nbsp;Return the resulting vertices in any order.</span></p><p><span style="font-size: 14pt;"><strong>Examples:&nbsp;</strong></span></p><pre><span style="font-size: 14pt;"><strong style="font-size: 14pt;">Input: </strong><span style="font-size: 18.6667px;">adj[][] = [[2], [2], [0, 1, 3], [2, 4], [3]]</span><strong style="font-size: 14pt;"><br></strong></span> &nbsp; <img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/914206/Web/Other/blobid1_1761821734.jpg" width="188" height="238"><br><span style="font-size: 14pt;"><strong style="font-size: 14pt;">Output: </strong><span style="font-size: 14pt;">[2, 3]
</span><strong style="font-size: 14pt;">Explanation: </strong><span style="font-size: 18.6667px;">If we choose vertices 2 or 3 as the root, the resulting tree has the minimum possible height, which is 2.</span><strong style="font-size: 14pt;"><br>  <img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/914206/Web/Other/blobid2_1761821775.jpg" width="532" height="266"><br></strong></span></pre><pre><span style="font-size: 14pt;"><strong style="font-size: 14pt;">Input: </strong><span style="font-size: 18.6667px;">adj[][] = [[1, 2, 3], [0], [0], [0]]</span><strong style="font-size: 14pt;"><br></strong></span>   <img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/914206/Web/Other/blobid0_1761826368.png" width="173" height="190"><br><span style="font-size: 14pt;"><strong>Output: </strong>[0]
<strong>Explanation: </strong>Only vertex 0 as root gives the minimum possible height, which is 1.<br>  <img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/914206/Web/Other/blobid2_1761826469.jpg" width="489" height="197"></span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
