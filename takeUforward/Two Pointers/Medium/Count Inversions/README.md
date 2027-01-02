# Count Inversions

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/count-inversions?source=commit-45&tab=solution&solution=optimal)

## Solved On
03 Jan 2027 at 01:21 am

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><p>
<strong>Prerequisites:</strong> <a href="https://takeuforward.org/practice/dsa/merge-sorting" target="_blank">Merge Sort</a>
</p>

<h3 id="solution-toc-intuition"><strong>Intuition&nbsp;</strong></h3>
<p>The optimal solution uses the concept of merge sort algorithm to count the inversion pairs in an array. Try to break down the problem as finding the count of inversion pairs in two sorted arrays. Finally, combine the count and return it. </p>
<h3 id="solution-toc-approach"><strong>Approach&nbsp;</strong></h3>
<ul>
<li>In order to solve this, keep two pointers i and j, where i will point to the first index of arr1[] and j will point to the first index of arr2[]. Now in each iteration, do the following:
<ul>
<li>If arr1[i] less than or equal to arr2[j]: These two elements cannot be a pair and so we will move the pointer i to the next position. </li><br></ul>
</li><li>Why we moved the i pointer: We know, that the given arrays are sorted. So, all the elements after the pointer j, should be greater than a2[j]. Now, as a1[i] is smaller or equal to arr2[j], it is obvious that arr1[i] will be smaller or equal to all the elements after arr2[j]. We need a bigger value of arr1[i] to make a pair and so we move the i pointer to the next position i.e. next bigger value.
</li><li>If arr1[i] greater than arr2[j]: These two elements can be a pair and so we will update the count of pairs. Now, here, we should observe that as arr1[i] is greater than arr2[j], all the elements after arr1[i] will also be greater than arr2[j] and so, those elements will also make pair with arr2[j]. So, the number of pairs added will be n1-i (where n1 = size of arr1[ ]). Now, we will move the j pointer to the next position.</li><br>
<strong>The steps of the merge() function are the following:</strong>
<li>In the merge function, we will use a temp array to store the elements of the two sorted arrays after merging. Here, the range of the left array is low to mid and the range for the right half is mid+1 to high.
</li><li>Now we will take two pointers left and right, where left starts from low and right starts from mid+1.
</li><li>Using a while loop( while(left &lt;= mid &amp;&amp; right &lt;= high)), we will select two elements, one from each half, and will consider the smallest one among the two. Then, we will insert the smallest element in the temp array. 
</li><li>After that, the left-out elements in both halves will be copied as it is into the temp array.
Now, we will just transfer the elements of the temp array to the range low to high in the original array</li><br>
<strong>Modifications in merge() and mergeSort(): </strong>
<li>In order to count the number of pairs, we will keep a count variable, cnt, initialized to 0 beforehand inside the merge().
</li><li>While comparing a[left] and a[right] in the 3rd step of merge(), if a[left] &gt; a[right], we will simply add this line: cnt += mid-left+1 (mid+1 = size of the left half)
</li><li>Now, we will return this cnt from merge() to mergeSort(). 
Inside mergeSort(), we will keep another counter variable that will store the final answer. With this cnt, we will add the answer returned from mergeSort() of the left half, mergeSort() of the right half, and merge(). Finally, we will return this cnt, as our answer from mergeSort().</li><br></ul>

<h3 id="solution-toc-dry-run"><strong>Dry Run&nbsp;</strong></h3>

<h3 id="solution-toc-example-1">Example 1</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Count Inversions - Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1785142696_KDvHMjwN.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Count Inversions - Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-example-2">Example 2</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Count Inversions - Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1785142746_k4I3KpyK.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Count Inversions - Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis"><strong>Complexity Analysis&nbsp;</strong></h3>
<strong>Time Complexity: </strong>  O(NxlogN), where N is size of the given array. We are not changing the merge sort algorithm except by adding a variable to it. So, the time complexity is as same as the merge sort. <br><br>
<strong>Space Complexity: </strong>  O(N),  in the merge sort there is use a temporary array to store elements in sorted order.</div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
