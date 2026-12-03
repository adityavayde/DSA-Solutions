# M-Coloring Problem


<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/m-coloring-problem-1587115620/1)

## Solved On
03 Dec 2026 at 09:38 am

---

## Problem Description

<p><span style="font-size: 18.6667px;">Given an undirected graph consisting of <strong>V</strong> vertices numbered from 0 to V - 1, represented by an adjacency list <strong>adj[][]</strong>,&nbsp;and an integer <strong>m</strong>, check whether the graph can be colored using at most <strong>m different colors</strong> such that no two adjacent vertices have the same color.</span></p><p><span style="font-size: 14pt;"><strong>Note:</strong> The graph may be connected or disconnected.</span></p><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input: </strong>adj[][] = [[1, 3, 2], [0, 3], [3, 0], [1, 2, 0]], m = 3
<strong>Output: </strong>true<strong>
Explanation: </strong>It is possible to color the given graph using 3 colors, for example, one of the possible ways vertices can be colored as follows:<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/893404/Web/Other/blobid3_1746162701.jpg" width="260" height="230"><br>Vertex 0: Color 1
Vertex 1: Color 2
Vertex 2: Color 2
Vertex 3: Color 3
</span></pre><pre><span style="font-size: 14pt;"><strong style="font-size: 14pt;">Input: </strong><span style="font-size: 18.6667px;">adj[][] = [[1, 2], [0, 2], [0, 1]], m = 2</span>
<strong style="font-size: 14pt;">Output: </strong><span style="font-size: 14pt;">false<br></span><strong style="font-size: 14pt;">Explanation: </strong><span style="font-size: 14pt;">It is not possible to color the given graph using only 2 colors because vertices 0, 1, and 2 form a triangle.</span></span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
