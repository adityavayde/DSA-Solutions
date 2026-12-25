# 10. Merge Intervals

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/merge-intervals?tab=solution)

## Solved On
25 Dec 2026 at 11:26 am

---

## Problem Description

<div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><section> <h3 id="solution-toc-intuition">Intuition</h3> <p> Think of intervals as blocks placed on a number line. If two blocks overlap, we can replace them with a single, larger block that starts at the earliest start point and ends at the latest end point. Sorting the intervals by their starting positions ensures that all overlapping intervals appear next to each other — making it easy to merge them in a single pass. The process feels like sweeping from left to right while joining touching or overlapping blocks. </p> </section>

<section> <h3 id="solution-toc-approach">Approach</h3> <ol> <li>Sort all intervals by their starting time. This ensures that any overlapping intervals appear consecutively.</li> <li>Initialize an empty list <code>merged</code> to store the merged intervals.</li> <li>Iterate through each interval one by one:</li> <ul> <li>If <code>merged</code> is empty or the current interval does not overlap with the last one in <code>merged</code>, simply add it.</li> <li>Otherwise, update the end of the last merged interval to be the maximum of both ends (merge them).</li> </ul> <li>After processing all intervals, return the <code>merged</code> list.</li> </ol> </section>

<h3 id="solution-toc-dry-run">Dry run:</h3>

<h6>Example 1</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1789647142_8_ztA2eu.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h6>Example 2</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 2" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1789647152_Ikzgezr6.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 2</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><section> <h3 id="solution-toc-solution">Solution</h3></section></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article">

<section><h3 id="solution-toc-complexity-analysis">Complexity Analysis</h3>
 <p><strong>Time Complexity: O(N log N)</strong>, sorting intervals takes O(N log N), and merging them in a single pass takes O(N).</p> <p><strong>Space Complexity: O(N)</strong>, for storing merged intervals; sorting may take additional O(1) or O(N) depending on implementation.</p> </section></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
