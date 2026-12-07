# 78. Merge K sorted Lists

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/merge-k-sorted-lists?tab=solution)

## Solved On
07 Dec 2026 at 08:09 pm

---

## Problem Description

<div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><section> <h3 id="solution-toc-intuition">Intuition</h3> <p> The problem resembles merging multiple sorted arrays. Instead of merging all lists sequentially, we merge them in pairs, similar to how merge sort divides and conquers. By halving the number of lists each round, each element participates in only O(log k) merges. This drastically improves efficiency compared to merging one-by-one. </p> </section> 

<section> <h3 id="solution-toc-approach">Approach</h3> <ol> <li>Start with an array of k sorted linked list heads.</li> <li>At each round, merge pairs of lists (0 with 1, 2 with 3, etc.).</li> <li>Each merge is a standard two-pointer operation for sorted lists.</li> <li>After each pass, the number of lists halves until only one remains.</li> <li>Return the final merged list’s head.</li> </ol> </section>

<h3 id="solution-toc-dry-run">Dry run:</h3>

<h6>Example 1</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1785080648_vIj6P6Yk.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h6>Example 2</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 2" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1785080679_5D329pvF.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 2</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><section> <h3 id="solution-toc-solution">Solution</h3></section></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-bg-4); --code-viewer-editor-surface: var(--color-bg-4);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article">

<section> <p><strong>Time Complexity: O(N log k)</strong>, where N is total nodes and k is number of lists. Each merge pass combines all nodes once over log k rounds.</p> <p><strong>Space Complexity: O(1)</strong> merges occur in-place with no auxiliary space (ignoring recursion stack).</p> </section></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
