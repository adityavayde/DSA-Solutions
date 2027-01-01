# Maximum Product Subarray in an Array

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/maximum-product-subarray-in-an-array?source=commit-45&tab=solution&solution=optimal)

## Solved On
01 Jan 2027 at 09:37 pm

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition:</h3>
<p>
    The goal is to find the subarray having the maximum product of elements. To solve the problem efficiently, we need to understand the following points:

    </p><ul>
        <li>The product of an even number of negative numbers result in a positive product, whereas the product of an odd number of negative numbers result in a negative product.</li>
        <li>If an array element is zero, considering it in the subarray will result in product as 0, giving the idea of skipping it.</li>
    </ul> <br>


    The multiplication of all the elements in the array could have been our answer if there were all positives or even negatives in the array (with no element as 0) but the problem arises when there are odd number of negative elements in the array. <br>

    <h5>Understanding:</h5>
    When the array has an odd number of negative elements, one must be excluded to make their product positive. Since the subarray must be contiguous, only the first or last negative element can be removed. By calculating the product from both directions — prefix and suffix — we can determine the maximum product subarray.
    
    <h5>When there are zeroes in the array?</h5>
    When there are zeroes in the array, the prefix and suffix will end up becoming zero. Hence, whenever the prefix or the suffix are found to be zero, it means that a zero element was found meaning that we must reassign them with the value 1. 

    <br>
    Note that the two-directional traversal (prefix and suffix) is achieved within a single loop, avoiding the need for separate iterations. This makes the solution more efficient while maintaining simplicity.
<p></p>

<h3 id="solution-toc-approach">Approach:</h3>
<p>
    </p><ul>
        <li>Initialize a variable to store the maximum product result.</li>

        <li>Maintain two running products: one for the prefix (left to right traversal) and one for the suffix (right to left traversal).
        </li>

        <li>Iterate through the array:
            <ul>
                <li>If the running product becomes zero, reset it to one to start a new subarray.</li>
                <li>Update the prefix product with the current element during the left-to-right traversal.</li>
                <li>Update the suffix product with the current element during the right-to-left traversal.</li>
            </ul>
        </li>

        <li>At each step, compute the maximum product using the current prefix and suffix products.</li>

        <li>Return the maximum product obtained after the traversal.</li>
    </ul>
<p></p>

<h3 id="solution-toc-dry-run">Dry run:</h3>

<h6>Example 1</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1787373290_5Oyh8IT6.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland"><span class="ImageSlider-module__5oY_MW__pagination">1 / 2</span></div><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h6>Example 2</h6></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Dry run example 2" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1787373335_RrDRFy3H.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Dry run example 2</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-solution">Solution:</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis">Complexity Analysis:</h3>
<p>
    <strong>Time Complexity: O(N)</strong>, where N is the size of the array <br>
    Traversing the given array using single for loop takes linear time. <br><br>

    <strong>Space Complexity: O(1)</strong>, as only couple of variables are used. 
</p></div>

---

## Solutions

### [solution2.java](./solution2.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
