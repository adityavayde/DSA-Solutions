# 31. Find Median from Data Stream

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/find-median-from-data-stream?tab=solution&solution=optimal)

## Solved On
08 Dec 2026 at 10:55 am

---

## Problem Description

<div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><section>
    <h3 id="solution-toc-intuition">Intuition :</h3>
    <p>
        Imagine keeping the smaller half of the numbers in one container and the larger half in another. 
        If we make sure these containers are always balanced in size, the median will always be found at the “tops” of these containers.  
        A max-heap helps retrieve the largest value of the smaller half, while a min-heap retrieves the smallest value of the larger half.  
        By keeping both halves balanced after every insertion, the median becomes instantly available without sorting the entire dataset each time.
    </p>
</section>

<section>
    <h3 id="solution-toc-approach">Approach :</h3>
    <ol>
        <li>Create two heaps:
            <ul>
                <li>A max-heap to store the smaller half of the numbers.</li>
                <li>A min-heap to store the larger half of the numbers.</li>
            </ul>
        </li>
        <li>When inserting a number:
            <ul>
                <li>If the number is less than or equal to the max-heap's top, push it to the max-heap.</li>
                <li>Otherwise push it to the min-heap.</li>
            </ul>
        </li>
        <li>Rebalance the heaps so that their size difference is never more than 1.</li>
        <li>To get the median:
            <ul>
                <li>If both heaps are equal in size, return the average of their tops.</li>
                <li>Otherwise, return the top of the heap with more elements.</li>
            </ul>
        </li>
    </ol>
</section>

<h3 id="solution-toc-dry-run">Dry Run:</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1783536459_Patiy8Ga.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><section>
    <h3 id="solution-toc-solution">Solution :</h3></section></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-bg-4); --code-viewer-editor-surface: var(--color-bg-4);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article">

<section>
    <h3 id="solution-toc-complexity-analysis">Complexity Analysis</h3>

    <p><strong>Time Complexity :</strong></p>
    <ul>
        <li><code>addNum</code>: O(log n)</li>
        <li><code>findMedian</code>: O(1)</li>
    </ul>

    <p><strong>Space Complexity:</strong> O(n)</p>
</section></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
