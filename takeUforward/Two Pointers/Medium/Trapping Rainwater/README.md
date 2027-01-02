# Trapping Rainwater

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/trapping-rainwater?source=commit-45&tab=solution&solution=optimal-approach)

## Solved On
03 Jan 2027 at 01:03 am

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition:</h3> 
<p>In earlier solution, storing the prefix and suffix maximums was taking extra space. However, at a particular height, only the minimum height (out of the left maximum height and right maximum height) was considered. This simple means that at a particular moment either the left maximum height or the right maximum height was useful.
    </p><h6>Understanding:</h6>
    It is impossible to find out the left and right barriers beforehand, but a clever way to traverse the array is by traversing it from both ends. The left and right maximum heights (barriers) can be maintained and based on these values the water on top of current height can be calculated using the formula: <br>
    <pre>           <code>water = min(leftMax, rightMax) - height</code>,</pre>
    where height is the height of current ground.
<p></p>
<p>
    This gives an idea of using two pointers that start from both ends of the array while maintaining the left and right barriers (maximum heights). Since, only the lower barrier (minimum height) is considered, out of the two pointers, only one (having minimum height) will move at a time which ensures that no potential taller height is missed. 
</p>

<h3 id="solution-toc-approach">Approach:</h3>
<ol>
   <li>Start with two pointers at the beginning and end of the array. Maintain two variables to keep track of the maximum heights encountered so far from both directions.</li>
   <li>Use a loop to move the pointers towards each other until they meet. Compare the heights at the current positions of the pointers.</li>
   <li>
    If the height at the left pointer is less than or equal to the height at the right pointer:
    <ul>
        <li>If the current height is less than the maximum height on the left, calculate the water trapped and add to the total.</li>
        <li>Otherwise, update the maximum height on the left. Move the left pointer to the right.</li>
    </ul>
   </li>

   <li>If the height at the right pointer is less:
    <ul>
        <li>If the current height is less than the maximum height on the right, calculate the water trapped and add to the total.</li>
        <li>Otherwise, update the maximum height on the right. Move the right pointer to the left.
        </li>
    </ul>
   </li>
   <li>
    Once the pointers meet, return the total trapped water.
   </li>
</ol>



<h2 id="solution-toc-dry-run">Dry run:</h2>

<h3 id="solution-toc-example-1">Example 1</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Trapping Rainwater - Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786628542_p0r5zV8K.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Trapping Rainwater - Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-example-2">Example 2</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1672 / 941; --image-slider-width-scale: 0.9994686503719449;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Trapping Rainwater - Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786628549_nckvbulE.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Trapping Rainwater - Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-solution">Solution:</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h4>Complexity Analysis:</h4>
<p><strong>Time Complexity: O(N)</strong> (where N is the size of given array) <br>
    The left and right pointers will traverse the whole array in total taking O(N) time.
</p>

<p><strong>Space Complexity: O(1)</strong> <br>
    Using only a couple of variables.   
</p></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
