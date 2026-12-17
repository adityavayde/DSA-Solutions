# Graph is Tree or Not

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/is-it-a-tree/1)

## Solved On
17 Dec 2026 at 10:27 am

---

## Problem Description

<p><span style="font-size: 18px;">Given an undirected graph with<strong> V</strong> vertices numbered from <strong>0</strong> to <strong>V - 1</strong> and an edge list <strong>edges[][]</strong>, where each edge is represented as [u, v], indicating an edge between vertices u and v, check whether the graph is a tree.</span></p><p><span style="font-size: 18px;">Return true if the graph is a tree; otherwise, return false.</span></p><p><span style="font-size: 18px;"><strong>Note:</strong> The input graph can have self-loops and multiple edges.</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong><strong>Input: </strong></strong>V = 4, edges = [[0, 1], [0, 2], [1, 2], [2, 3]]<br></span><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/934988/Web/Other/blobid0_1795254401.png" width="232" height="189"> <br><span style="font-size: 18px;"><strong>Output: </strong>false</span>
<span style="font-size: 18px;"><strong>Explanation: </strong><span style="font-size: 14pt;">T</span></span><span style="font-size: 14pt;">he graph contains a cycle, therefore it is not a tree.
</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>V</span><span style="font-size: 14pt;"> = 4, edges = [[0, 1], [1, 2], [2, 3]]<br></span><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/934988/Web/Other/blobid1_1795254425.png" width="221" height="180"> <br><span style="font-size: 18px;"><strong>Output:</strong> true</span>
<span style="font-size: 18px;"><strong>Explanation:</strong> </span><span style="font-size: 14pt;">Every node is connected and the graph has no cycles, so it is a tree.
</span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
