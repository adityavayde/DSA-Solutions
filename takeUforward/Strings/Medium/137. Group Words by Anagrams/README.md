# 137. Group Words by Anagrams

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/group-words-by-anagrams?tab=solution&solution=optimal)

## Solved On
29 Dec 2026 at 10:51 pm

---

## Problem Description

<div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h2 id="solution-toc-intuition">Intuition</h2>
<p>Instead of sorting each string, count the frequency of each character (26 lowercase English letters). Two words with identical frequency arrays are anagrams. This method avoids sorting and uses a fixed-size signature per word.</p>

<h2 id="solution-toc-approach">Approach</h2>
<ol>
  <li>For each word:
    <ul>
      <li>Initialize a 26-length frequency array to zero.</li>
      <li>Count occurrences of each character.</li>
      <li>Convert the frequency array into a string or tuple as a key.</li>
      <li>Group words by this frequency key.</li>
    </ul>
  </li>
  <li>Collect and return the groups.</li>
</ol>


<h2 id="solution-toc-dry-run">Dry Run</h2>
<h2 id="solution-toc-example-1">Example 1</h2></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container ImageSlider-module__5oY_MW__containerSingle" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Group Words by Anagrams - Optimal" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1785499930_sOkKQfUv.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Group Words by Anagrams - Optimal</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h2 id="solution-toc-example-2">Example 2</h2></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container" style="--image-slider-aspect-ratio: 1536 / 1024; --image-slider-width-scale: 0.84375;"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1785820137_O1w-h4UA.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland"><span class="ImageSlider-module__5oY_MW__pagination">1 / 2</span></div><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h2 id="solution-toc-solution">Solution</h2></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-card-1); --code-viewer-editor-surface: var(--color-card-1);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h2 id="solution-toc-complexity-analysis">Complexity Analysis</h2>
<ul>
  <li><strong>Time Complexity:</strong> O(n × m), where <code>n</code> is the number of strings and <code>m</code> is the maximum string length.</li>
  <li><strong>Space Complexity:</strong> O(n × m), for storing frequency maps and groups.</li>
</ul></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
