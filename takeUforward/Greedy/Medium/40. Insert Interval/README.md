# 40. Insert Interval

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/insert-interval?tab=solution)

## Solved On
26 Dec 2026 at 12:25 am

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition</h3>
Inserting a new interval into a sorted list of non-overlapping intervals involves a straightforward approach. Start by adding intervals that come completely before the new interval. For intervals that overlap with the new one, adjust the start and end times to merge them into a single interval. After handling the overlapping intervals, add any remaining intervals that come after the new interval. 
<h3 id="solution-toc-approach">Approach</h3>
<ul>
  <li>Initialize Result Structure: Start by creating an empty 2D array to store the resulting list of intervals after insertion and merging. Also, set up an index to keep track of your position as you iterate through the intervals.</li>
  <li>Insert Intervals Before the New Interval: Go through the intervals that end before the new interval starts. These intervals do not overlap with the new interval and can be directly added to the result.</li>
  <li>Merge Overlapping Intervals: Next, look at the intervals that start before or at the same time the new interval ends. These intervals overlap with the new interval and need to be merged. Update the new interval’s start time to the earliest start time and its end time to the latest end time among the overlapping intervals.</li>
  <li>Add the Merged Interval: Once all overlapping intervals have been merged, add the new interval, now updated with its new start and end times, to the result.</li>
  <li>Insert Remaining Intervals: Finally, add any intervals that start after the new interval ends. These intervals do not overlap with the new interval and can be directly added to the result.</li>
  <li>Return the Result: The result array now contains the updated list of intervals, with the new interval correctly inserted and merged.</li>
</ul>
<h3 id="solution-toc-dry-run">Dry Run</h3>
<h3 id="solution-toc-example-1"><strong>Example 1</strong></h3><p></p></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Insert Interval" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1784710885_ZZBzY39f.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Insert Interval</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><p></p>
<h3 id="solution-toc-example-2">Example 2</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Insert Interval" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1785237726_mzZSYRHq.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Insert Interval</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><p></p>
<h3 id="solution-toc-solution">Solution</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis">Complexity Analysis</h3>
<strong>Time Complexity: O(N) </strong>where N is the number of intervals.This is because we iterate through the intervals linearly in a single pass. 
<p></p>
During this pass, we perform three main operations: inserting intervals that come before the new interval, merging overlapping intervals with the new interval, and inserting intervals that come after the new interval. 
<p></p>Each of these operations is done within the same traversal of the intervals array, ensuring that the algorithm maintains a linear time complexity.
<p></p>
<p></p>
<strong>Space Complexity: O(N) </strong> where N is the number of intervals. We use an additional space to store the result list of intervals. In the worst case, where all intervals need to be included in the result list, the size of the result list will be equal to the size of the input list plus one.</div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
