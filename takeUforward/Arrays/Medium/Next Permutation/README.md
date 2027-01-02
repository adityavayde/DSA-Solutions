# Next Permutation

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/next-permutation?source=commit-45&tab=solution&solution=optimal)

## Solved On
02 Jan 2027 at 02:24 pm

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition</h3>
<p>
    To find the next lexicographical permutation of an array, the key is to make the smallest possible change that results in a larger arrangement. <br><br>
    
    The process begins by identifying a position in the array — called the <strong>pivot</strong> — where the value is smaller than the value immediately to its right. This break in descending order indicates where an increase in the permutation is possible. The pivot is the point from where the array stops being in non-increasing order when scanned from right to left. <br><br>

    Once the pivot is found, the goal is to make the next permutation just slightly larger. To do this, scan from the end again to find the <strong>first number greater than the pivot</strong>. Swapping these two values ensures the increase in the number is minimal, keeping the permutation as close as possible to the original. <br><br>

    After the swap, the portion of the array after the pivot is still in descending order, which is the highest possible order for those elements. To obtain the <strong>smallest possible suffix</strong>, this subarray can be reversed so that the elements are arranged in ascending order. This guarantees the next immediate permutation in lexicographical order.
</p>


<h3 id="solution-toc-approach">Approach</h3>
<p>
    </p><ul>
        <li>Start from the end of the array.</li>
        <li>Find the first index where a smaller number is followed by a larger one.</li>
        <li>If no such index is found, the array is the last permutation. </li>
        <li>In that case, reverse the entire array and return.</li>
        <li>Otherwise, find the first number from the end that is greater than the number at the found index.</li>
        <li>Swap these two numbers.</li>
        <li>Reverse the subarray after the swapped index.</li>
        <li>This gives the next lexicographically greater permutation.</li>
    </ul>
<p></p>
<h3 id="solution-toc-dry-run">Dry Run</h3>
<h3 id="solution-toc-example-1">Example 1</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1784524582_v762RqTR.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-example-2">Example 2</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="edge case" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1785157325_0xIOv-Ht.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">edge case</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-solution">Solution</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis">Complexity Analysis</h3>
<p>
    <strong>Time Complexity: O(N)</strong>, where N is the size of the input array.<br>
    Finding the pivot takes O(N) time. Finding the next greater element also takes O(N) in the worst case. And, reversing the subarray takes O(N). All this adds up to a total of O(N) time complexity.<br><br>

    <strong>Space Complexity: O(1)</strong>, as the modification is done in-place and no extra data structure was used apart from a few variables.
</p></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
