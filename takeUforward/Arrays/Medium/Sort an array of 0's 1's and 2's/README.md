# Sort an array of 0's 1's and 2's

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/sort-an-array-of-0's-1's-and-2's?source=commit-45&tab=solution&solution=better)

## Solved On
02 Jan 2027 at 08:49 am

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition"><strong>Intuition</strong></h3>
<p>The better way is to keep the count of 0's, 1's and 2's. Since there are only 3 distinct values in the array so it's easy to maintain the count of all. Then we can overwrite the array based on the frequencies of 0's, 1's, 2's.</p>
<h3 id="solution-toc-approach"><strong>Approach&nbsp;</strong></h3>
<li>Initialize 3 variables to maintain the count of 0, 1 and 2 &amp; iterate in the array to store the frequencies of the 0's, 1's, 2's in their corresponding variables.
</li><li>Perform a 2nd traversal of array, to overwrite the array according to the frequencies, first filling up the indices by 0's, then by 1's and at last by 2's. Finally return the array.</li><br>


<h3 id="solution-toc-dry-run"><strong>Dry Run&nbsp;</strong></h3>
<h3 id="solution-toc-example-1">Example 1</h3>
<p></p></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Sort an array of 0's 1's and 2's - Better" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1790787900_5epq_YWE.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Sort an array of 0's 1's and 2's - Better</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><p></p>
<h3 id="solution-toc-example-2">Example 2</h3>
<p></p></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Sort an array of 0's 1's and 2's - Better" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1790788206__RVw1hDB.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Sort an array of 0's 1's and 2's - Better</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><p></p>

<h3 id="solution-toc-solution"><strong>Solution&nbsp;</strong></h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis"><strong>Complexity Analysis&nbsp;</strong></h3>
<strong>Time Complexity:</strong> O(N)+O(N) = O(2N), where N is the size of the array. There are 2 traversals in the array to count the frequencies then in second iteration we are overwriting.<br><br>
<strong>Space Complexity:</strong> O(1) no extra space used.</div>

---

## Solutions

### [solution3.java](./solution3.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
