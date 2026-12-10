# Count of odd numbers in Array

<div align="left">

![Difficulty: Basic](https://img.shields.io/badge/Difficulty-Basic-3B82F6?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Basic

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/count-of-odd-numbers-in-array?category=basic-arrays&source=strivers-a2z-dsa-sheet&tab=solution)

## Solved On
11 Dec 2026 at 12:50 am

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition:</h3>
<p>A simple way to solve this problem is by traversing the whole array and checking each element if it is odd. The count of the odd numbers found will be the answer.</p>

<h3 id="solution-toc-approach">Approach:</h3>
<ul>
    <li>Initialize a counter to zero to keep track of odd numbers. Initialize a for loop to iterate through each element in the array.</li>
    <li>For each element, check if it is odd by checking it divisibility by 2 and increment counter if odd.</li>
    <li>After iterating through all elements, the counter will contain the total count of odd numbers.</li>
</ul>

<h3 id="solution-toc-dry-run">Dry Run:</h3>
<h3 id="solution-toc-example-1">Example 1</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Count of odd numbers in array" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786251201_pMRDuq8q.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Count of odd numbers in array</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-example-2">Example 2</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Count of odd numbers in array" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786251221_8r3QC17s.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Count of odd numbers in array</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-solution">Solution:</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-bg-4); --code-viewer-editor-surface: var(--color-bg-4);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis">Complexity Analysis:</h3>

<p><strong>Time Complexity : O(N)</strong> <br>
Each element in the array has to be inspected once to determine if it's odd, resulting in a linear time complexity where <em>N</em>  is the number of elements in the array.</p>

<p><strong>Space Complexity : O(1) </strong> <br>
The space used is constant, as we only use a single counter regardless of the size of the input array.
</p></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
