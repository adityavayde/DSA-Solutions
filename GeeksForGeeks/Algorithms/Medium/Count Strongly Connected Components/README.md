# Count Strongly Connected Components

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1)

## Solved On
05 Dec 2026 at 09:22 pm

---

## Problem Description

<p data-pm-slice="1 1 []"><span style="font-size: 14pt;">Given a directed graph with <strong>V</strong> vertices labeled from <strong>0</strong> to <strong>V - 1</strong>, represented by an adjacency list <strong>adj[][]</strong>, find the number of strongly connected components (SCCs) in the graph.</span></p><p><span style="font-size: 14pt;">A strongly connected component is a maximal set of vertices in which every vertex is reachable from every other vertex in the same set.</span></p><p><strong><span style="font-size: 14pt;">Examples:</span></strong></p><pre><span style="font-size: 14pt; font-family: 'andale mono', monospace;"><strong style="font-family: 'andale mono', monospace; font-size: 14pt;">Input:</strong><span style="font-family: 'andale mono', monospace; font-size: 14pt;"> adj[][] = [[1], [2], [0, 3], [4], [3, 5], []]<br></span><span style="font-family: andale mono, monospace;"><span style="font-size: 18.6667px;"><strong>Output:</strong> 3<br></span></span><strong style="font-family: 'andale mono', monospace; font-size: 14pt;">Explanation</strong><span style="font-family: andale mono, monospace;"><span style="font-size: 14pt;">: The strongly connected components are: {0, 1, 2}, {3, 4} and {5}. Therefore, the total number of SCCs is 3.
 </span></span></span><img style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;" src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/933448/Web/Other/blobid1_1788521575.png" width="302" height="167"></pre><pre><span style="font-size: 14pt; font-family: 'andale mono', monospace;"><strong>Input: </strong><span style="font-size: 18px; font-family: monospace;">adj[][] = [[1], [2], [0]]</span><strong><br></strong><strong>Output: </strong>1
<strong>Explanation</strong>: All of the nodes are connected to each other. So, there's only one SCC.<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/933448/Web/Other/blobid2_1788521621.jpg" width="238" height="158"></span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
