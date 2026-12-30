# 265. Count subarrays with given sum

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/count-subarrays-with-given-sum?tab=solution&solution=optimal)

## Solved On
30 Dec 2026 at 11:46 am

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition</h3>
<p>In this approach, we will use the concept of prefix sums to solve the problem. The prefix sum of a subarray ending at index <em>i</em> is simply the sum of all the elements up to that index.</p>

<p><strong>Observation:</strong></p>

<p>Assume the prefix sum of a subarray ending at index 𝑖 is 𝑥. Within this subarray, we look for another subarray ending at 𝑖 whose sum is 𝑘. If such a subarray exists, the prefix sum of the remaining part must be 𝑥−𝑘. For a subarray ending at index 𝑖 with a prefix sum 𝑥, removing the segment with a prefix sum of 𝑥−𝑘 leaves a segment whose sum is 
𝑘. The number of subarrays with sum 𝑘 is equal to the number of subarrays with a prefix sum of 𝑥−𝑘.</p>

<p></p></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1544 / 561; --image-slider-width-scale: 1;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="CountSubarray" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1787569272_Hpvtoq_n.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">CountSubarray</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><p></p>
<p>Instead of directly searching for subarrays with sum 𝑘, we track the occurrence of each prefix sum using a map. The map stores each prefix sum along with its frequency. At each index 𝑖, we check the map to find how many times subarrays with the prefix sum 𝑥−𝑘 have occurred and add this number to our answer. This process is applied for all indices from 0 to 𝑛−1, where 𝑛 is the size of the array.</p>
<h3 id="solution-toc-approach">Approach</h3>
<ol>
        <li>First, declare a map to store the prefix sums and their counts. Initially, set the value of 0 to 1 in the map to handle cases where a subarray equals the target sum <em>k</em>.</li>
        <li>Now, run a loop from index 0 to <em>n-1</em> (where <em>n</em> is the size of the array). For each index <em>i</em>, we will add the current element <em>arr[i]</em> to the prefix sum, calculate the required prefix sum <em>x-k</em>, add the occurrence of the prefix sum <em>x-k</em> (i.e., <code>map[x-k]</code>) to our answer, and store the current prefix sum in the map, increasing its count by 1.</li>
        <li>Setting the initial value of 0 to 1 in the map is crucial for handling edge cases. For example, if the array is [3, -3, 1, 1, 1] and <em>k</em> is 3, at index 0, the prefix sum is 3, which equals <em>k</em>. The prefix sum of the part to be removed should be <em>x-k = 3-3 = 0</em>.</li>
        <li>Without setting the value of 0 beforehand, the map would return 0 for the key 0, meaning we wouldn't count the subarray starting from the beginning correctly. By setting the initial value of 0 to 1, ensure that such subarrays are correctly counted from the start. This adjustment ensures that any subarray starting at the beginning of the array and equalling <em>k</em> is not overlooked.</li>
    </ol>
<h3 id="solution-toc-dry-run">Dry run:</h3>

<h6>Example 1</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786997499_36iAiP5K.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h6>Example 2</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 2" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786997508_YXQ3sRvO.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 2</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis-nbsp"><strong>Complexity Analysis&nbsp;</strong></h3>

<p><strong>Time Complexity: O(N) or O(NxlogN)</strong>  depending on the map data structure used, where N is the size of the array. For example, if we use an unordered_map in C++, the time complexity will be O(N), but if we use a map, the time complexity will be O(NxlogN). The minimum complexity is O(N) as we are using a single loop to traverse the array.</p>

<p><strong>Space Complexity: O(N)</strong>  as we are using a map data structure.</p></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
