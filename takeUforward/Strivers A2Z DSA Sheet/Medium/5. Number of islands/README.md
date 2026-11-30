# 5. Number of islands

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/number-of-islands?tab=solution)

## Solved On
30 Nov 2026 at 07:04 pm

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition:</h3> 
<p>
    <strong>How to solve this problem using a graph?</strong> <br> 
    Think of all the cells in the grid as nodes or vertices which are connected through each other via 8 edges.
</p>
<p>
    <strong>How to traverse the neighbours efficiently?</strong> <br> 
    The 8 neighbours of the current cell can be shown like this: <br> <br></p></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/premium/Graphs/Traversal Problems/Number of islands/nieghbors-PCKbhKGS" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><br>

    It is clear from the above image that:
    <p></p><ul>
        <li>row can be row-1, row, row+1. Or deltaRow varies from -1 to 1.</li>
        <li>col can be col-1, col, col+1. Or deltaCol varies from -1 to 1.</li>
    </ul>
    <br>
    Therefore, to effectively traverse all the neighbors, two loops can be used. 
<p></p>

<h3 id="solution-toc-approach">Approach:</h3>
<ol>
    <li>Determine the dimensions of grid. Create a 2D visited array and initialize all values as false. Initialize a counter for the number of islands.</li>
    <li>Loop through each cell in the grid. If the cell is land and not yet visited, it signifies the start of a new island. 
    </li>
    <li>Use BFS to explore all connected land cells starting from this cell and mark them visited.Increase the island count after completing the BFS for the current island.</li>
</ol>

<h3 id="solution-toc-dry-run">Dry run:</h3>

<h6>Example 1</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1784696991_sCZkpYx5.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h6>Example 2</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 2" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786596357_qegVp_Xd.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 2</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-4" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-solution">Solution:</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-bg-4); --code-viewer-editor-surface: var(--color-bg-4);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h4>Complexity Analysis:</h4>
<p><strong>Time Complexity: O(N*M)</strong> (where N and M are the dimensions of the grid) <br>
    </p><ul>
        <li>Running a nested loop to traverse every cell of grid takes O(N*M) time.</li>
        <li>In total, the traversal will be performed on grids taking overall at most of O(9*N*M) time.</li>
    </ul>
<p></p>

<p><strong>Space Complexity: O(N*M)</strong> <br> <br>
Because of the visited array, it takes up O(N*M) space and the queue space will also be O(N*M) at most.</p></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
