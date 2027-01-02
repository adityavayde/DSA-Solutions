# 4. Sum

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/4-sum?source=commit-45&tab=solution&solution=optimal)

## Solved On
02 Jan 2027 at 02:35 pm

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition"><strong>Intuition</strong></h3>
The optimal approach is based on similar idea from <a href="/practice/dsa/two-sum"><strong>2-Sum</strong></a> and <a href="/practice/dsa/3-sum"><strong>3-Sum</strong></a> problem, which is sorting the entire array in the first step and to get the unique quads and using pointers to keep getting unique quads. <p></p> 

<h3 id="solution-toc-approach-nbsp"><strong>Approach&nbsp;</strong></h3>
<li>Sort the entire array and iterate from 0 to n-1 in the array where n is length of the array, lets call the loop variable i. In each iteration, i will be fixed for all different values of the rest of the 3 pointers. Inside the loop, first check if the current and the previous element is the same and if it is, do nothing and continue to the next value of i.</li>
<li>After the first check inside the loop, introduce another fixed pointer j(runs from i+1 to n-1). Again check for duplicate elements and only perform any further operation if the elements are different.</li>
<li>Now, there will be 2 moving pointers i.e. k(starts from j+1) and l(starts from the last index). The pointer k will move forward and the pointer l will move backward in the array until they cross each other while the value of i and j will be fixed.</li>
<li>Check the sum i.e. nums[i]+nums[j]+nums[k]+nums[l], if the sum is greater, then the idea is to minimize the sum, hence we need lesser elements and so decrease the value of l and if the sum is lesser than the target, we need a bigger value and so we will increase the value of k.</li> 
<li>If the sum is equal to the target, simply insert the quad i.e. nums[i], nums[j], nums[k], and nums[l] into answer and move the pointers k and l skipping the duplicate elements(i.e. by checking the adjacent elements while moving the pointers). Finally, return the list of unique quadruplets.</li>

<h3 id="solution-toc-dry-run"><strong>Dry Run</strong></h3>
<h3 id="solution-toc-example-1">Example 1</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="4 Sum Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786111576_WeEIFrXO.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">4 Sum Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-example-2">Example 2</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="4 Sum Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786111622_mMyFVTrd.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">4 Sum Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis-nbsp"><strong>Complexity Analysis&nbsp;</strong></h3>
<strong>Time Complexity:</strong> O(N<sup>3</sup>), where N is the size of the given array.<br>
Sorting the array takes O(NlogN) time, and the 3 nested loops take O(N<sup>3</sup>) time. Thus, the overall time complexity is O(N<sup>3</sup>) + O(NlogN), which boils down to O(N<sup>3</sup>). <br><br>
<strong>Space Complexity:</strong> O(no. of quadruplets), this space is only used to store the answer. No extra space is used to solve this problem. So, from that perspective, space complexity can be written as O(1).</div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
