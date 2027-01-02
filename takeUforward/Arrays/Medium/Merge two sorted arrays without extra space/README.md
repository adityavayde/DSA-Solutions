# Merge two sorted arrays without extra space

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/merge-two-sorted-arrays-without-extra-space?source=commit-45&tab=solution&solution=optimal-iii)

## Solved On
03 Jan 2027 at 12:47 am

---

## Problem Description

<div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition</h3>
<p>
    Since both arrays are already sorted, the largest element in the merged array must come from the end of one of the two arrays. By comparing the elements from the back and placing the larger one at the last available position, the merging can be done efficiently without using extra space. Repeating this step ensures that all positions are filled in correct order, ultimately producing a fully sorted array within the first array itself.
</p>

<h3 id="solution-toc-algorithm">Algorithm</h3>
<p>
    </p><ul>
        <li>Start comparing elements from the end of both arrays.</li>
        <li>Pick the larger element and place it at the current last available position in the first array.</li>
        <li>Move the pointer of the array from which the element was taken one step back.</li>
        <li>Repeat this process until all elements from the second array are placed.</li>
        <li>The first array now contains all elements in sorted order.</li>
    </ul>
<p></p>

<h3 id="solution-toc-dry-run">Dry run:</h3>

<h6>Example 1</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786183850_LVeNc2kj.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h6>Example 2</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 2" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786183896_Q7atZiA5.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 2</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-solution">Solution</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis">Complexity Analysis</h3>
<p>
    <b>Time Complexity: O(N + M)</b>, where N and M are the sizes of the given arrays. <br>
    Because a single linear traversal is performed from the end of both arrays, with each element being processed at most once. <br><br>

    <b>Space Complexity: O(1)</b>, as only couple of variables are used. 
</p></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
