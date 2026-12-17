# 44. Trie Implementation and Advanced Operations

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/trie-implementation-and-advanced-operations?tab=solution)

## Solved On
18 Dec 2026 at 01:22 am

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-intuition">Intuition</h3>
<p>Refer to this <a href="/practice/dsa/trie-implementation-and-operations" style="text-decoration:underline">article</a> to get the basic idea about Tries.</p>
<h3 id="solution-toc-approach">Approach</h3>
<h6>To Insert a Node in the Prefix Trie</h6>
 <ul>
        <li>Begin at the root node.</li>
        <li> Iterate through each character in the word. For each character:
            <ul>
                <li>Verify if a child node for that character exists.</li>
                <li>If it doesn't, create a new node for the character and link it to the current node.</li>
                <li>Increase the prefix count for each node.</li>
            </ul>
        </li>
        <li>Finally, increase the end count for the last node of the word.</li>
    </ul></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1789487616_VVlcyOyT.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h6>To Count the Number of Words Equal to the Given Word in the Trie</h6>
<ul>
        <li> Begin at the root node.</li>
        <li> Iterate through each character in the word. For each character:
            <ul>
                <li>Traverse down the Trie by following the characters of the word.</li>
                <li>If any character is not found, return 0 (indicating the word is not in the Trie).</li>
            </ul>
        </li>
        <li> Once all characters are found, return the end count of the node corresponding to the last character.</li>
    </ul></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 2" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1789487624_jamwDqpL.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 2</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article"><h6>To Count the Number of Words Starting with the Given Word in the Trie</h6>
<ul>
        <li>Begin at the root node.</li>
        <li>Iterate through each character in the prefix. For each character:
            <ul>
                <li>Move down the Trie by following the characters of the prefix.</li>
                <li>If any character is not found, return 0 (indicating no words start with the given prefix).</li>
            </ul>
        </li>
        <li> Once all characters are found, return the prefix count of the node corresponding to the last character.</li>
    </ul></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 3" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1789487631_v5bRUawR.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 3</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-4" class="ArticleParser-module__R__VNG__article"><h6>To Erase the Given Word from the Trie</h6>
<ul>
        <li>Begin at the root node.</li>
        <li>Iterate through each character in the word. For each character, move down the Trie following the characters of the word and at each node:
            <ul>
                <li>Decrease the prefix count.</li>
                <li>It is assumed that the word to be erased is always present in the Trie.</li>
            </ul>
        </li>
        <li>Once the end of the word is reached, decrease the end count.</li>
    </ul></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 4" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1789488101_ZwhX0XQH.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 4</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-5" class="ArticleParser-module__R__VNG__article"><h2 id="solution-toc-dry-run">Dry run</h2>
<h3 id="solution-toc-example-1">Example 1</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Trie Implementation and Advanced Operations" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786357967_rOKVGJOr.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Trie Implementation and Advanced Operations</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-6" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-example-2">Example 2</h3></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Trie Implementation and Advanced Operations" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1786358715_0Ny7rrpu.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Trie Implementation and Advanced Operations</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"></div></div></div></div></div></div></div><div data-article-segment="html-7" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-solution">Solution</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-bg-4); --code-viewer-editor-surface: var(--color-bg-4);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h3 id="solution-toc-complexity-analysis">Complexity Analysis</h3>
<strong>Time Complexity:  O(N) </strong> where N is the length of the word or prefix being processed.
<ul>
        <li><strong>Each method (inserting a word, counting words equal to a given word, counting words starting with a prefix, and erasing a word) involves traversing the Trie for each character of the input word or prefix.</strong></li>
        <li><strong>Thus, the time complexity is linear relative to the length of the word or prefix being processed.</strong></li>
    </ul>
<br>
<strong>Space Complexity: O(N)</strong> where N is the total number of characters across all words inserted into the Trie. The space complexity depends on the number of unique words added to the Trie and the average length of these words.</div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
