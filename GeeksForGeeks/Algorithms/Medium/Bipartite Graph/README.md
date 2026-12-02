# Bipartite Graph

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: GeeksForGeeks](https://img.shields.io/badge/Platform-GeeksForGeeks-2F8D46?style=for-the-badge&logo=geeksforgeeks&logoColor=white)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/bipartite-graph/1)

## Solved On
02 Dec 2026 at 10:29 pm

---

## Problem Description

<p><span style="font-size: 18px;">Given an undirected graph represented by an adjacency list<strong> adj[][]</strong>, check whether the graph is bipartite or not.</span></p><p dir="ltr" style="box-sizing: border-box; margin: 0px 0px 10px; padding: 0px; border: 0px; font-size: 18px; vertical-align: baseline; color: #273239; font-family: Nunito, sans-serif; letter-spacing: 0.162px; background-color: #ffffff;"><span style="box-sizing: border-box; margin: 0px; padding: 0px; border: 0px; vertical-align: baseline;">A</span><span style="box-sizing: border-box; margin: 0px; padding: 0px; border: 0px; vertical-align: baseline;">&nbsp;</span><span style="box-sizing: border-box; margin: 0px; padding: 0px; border: 0px; vertical-align: baseline;"><a href="https://www.geeksforgeeks.org/what-is-bipartite-graph/" target="_blank" rel="noopener">bipartite graph</a></span><strong style="box-sizing: border-box; margin: 0px; padding: 0px; border: 0px; vertical-align: baseline;">&nbsp;</strong><span style="color: #273239; font-family: Nunito, sans-serif;"><span style="font-size: 18px; letter-spacing: 0.162px;">is a graph whose vertices can be colored using two colors such that no two adjacent vertices have the same color. Equivalently, the vertices can be divided into two disjoint sets such that:</span></span></p><ul><li dir="ltr" style="box-sizing: border-box; border: 0px; font-size: 18px; vertical-align: baseline; color: #273239; font-family: Nunito, sans-serif; letter-spacing: 0.162px; background-color: #ffffff;"><span style="color: #273239; font-family: Nunito, sans-serif;"><span style="font-size: 18px; letter-spacing: 0.162px;">Every edge connects a vertex from one set to a vertex in the other set.</span></span></li><li dir="ltr" style="box-sizing: border-box; border: 0px; font-size: 18px; vertical-align: baseline; color: #273239; font-family: Nunito, sans-serif; letter-spacing: 0.162px; background-color: #ffffff;"><span style="color: #273239; font-family: Nunito, sans-serif;"><span style="font-size: 18px; letter-spacing: 0.162px;">No edge connects two vertices within the same set.</span></span></li></ul><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>adj[][] = [[1], [0, 2], [1]]
<img src="https://media.geeksforgeeks.org/wp-content/uploads/20240926114602/Bipartite-Graph.webp" alt="Bipartite-Graph" width="254" height="226">
<strong>Output: </strong>true
<strong>Explanation: </strong></span><span style="font-size: 18px;">The vertices can be colored using two colors such that every pair of adjacent vertices has different colors.</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>adj[][] = [[3, 2], [2], [0, 1, 3], [0, 2]]<br></span><br><br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/700410/Web/Other/blobid0_1735020917.webp" width="319" height="212"><br><br><span style="font-size: 18px;"><strong>Output: </strong>false <br><strong>Explanation:</strong> </span><span style="font-size: 18px;">The vertices form a triangle, so it is not possible to color them using two colors without two adjacent vertices having the same color.</span></pre>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
