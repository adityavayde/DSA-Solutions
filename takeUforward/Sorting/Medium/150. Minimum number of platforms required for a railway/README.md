# 150. Minimum number of platforms required for a railway

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/minimum-number-of-platforms-required-for-a-railway?tab=solution&solution=optimal-approach)

## Solved On
11 Dec 2026 at 12:47 am

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition</h3>
Start by sorting both the arrival and departure times. Once these times are sorted, it becomes much easier to keep track of the trains currently at the station. By moving through these sorted times, we can count how many trains have arrived but not yet departed at any given moment. The difference between the number of arrivals and departures at each point will tell us how many platforms are needed at that time. The highest number of platforms required during these times gives us the final answer.
<h3 id="solution-toc-approach">Approach</h3>
<ul>
  <li>Start by sorting both the arrival and departure arrays. Sorting helps in managing the train schedules efficiently.</li>
  <li>Initialize two pointers, one for the arrival array and one for the departure array. These pointers will help in traversing both arrays simultaneously.</li>
  <li>Also, initialize two variables to keep track of the count of platforms needed at any time and the maximum number of platforms needed.</li>
  <li>Use a loop to iterate through the arrival and departure times. Compare the current arrival time with the current departure time using the two pointers.</li>
  <li>If the arrival time is less than or equal to the departure time, it means a train has arrived before the earliest train has departed, so increment the count of platforms needed and move the arrival pointer to the next train.</li>
  <li>If the arrival time is greater than the departure time, it means a train has departed, freeing up a platform. Decrement the count of platforms needed and move the departure pointer to the next train.</li>
  <li>After each comparison, update the maximum number of platforms needed if the current count exceeds the previous maximum.</li>
  <li>Continue this process until you have processed all trains, then return the maximum number of platforms needed, which will be the final answer.</li>
</ul>
<h3 id="solution-toc-dry-run">Dry Run</h3>

<h3 id="solution-toc-example-1">Example 1</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Minimum number of platforms required for a railway Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786734361_Qs91ckpv.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Minimum number of platforms required for a railway Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-example-2">Example 2</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Minimum number of platforms required for a railway Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786734362_NFfCFXMK.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Minimum number of platforms required for a railway Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article">

<p></p>
<h3 id="solution-toc-solution">Solution</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-bg-4); --code-viewer-editor-surface: var(--color-bg-4);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis">Complexity Analysis</h3>
<strong>Time Complexity: O(N log N)</strong> where N is the size of each array.This is primarily due to the sorting operations on the arrival and departure arrays, each taking  O(N log N). The subsequent traversal of the arrays using the two-pointer technique takes O(N), but this does not affect the overall complexity, which is dominated by the sorting step. Therefore, the combined time complexity remains O(N log N).
<p></p>
<p></p>
<strong>Space Complexity: O(1)</strong> as no extra space is used.</div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
