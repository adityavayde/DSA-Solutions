# 82. Accounts merge

<div align="left">

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-F59E0B?style=for-the-badge)
![Platform: takeUforward](https://img.shields.io/badge/Platform-takeUforward-E11D48?style=for-the-badge)
![Language: Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge)

</div>

## Difficulty: Medium

## Platform: takeUforward

## Problem Link
[View Problem](https://takeuforward.org/practice/dsa/accounts-merge?tab=problem)

## Solved On
20 Dec 2026 at 05:53 pm

---

## Problem Description

<div><div class="mx-auto w-full py-4"><div class="relative mx-auto aspect-video overflow-hidden bg-black w-full"><div class="absolute inset-0 z-10"><div class="h-full w-full"></div></div></div></div></div><div data-article-segment="html-1" class="ArticleParser-module__R__VNG__article"><p>
    <strong>Pre Requisite:</strong> <a href="/practice/dsa/disjoint-set-" target="_blank">Disjoint Set</a>
</p>

<h3 id="solution-toc-intuition">Intuition:</h3> 
<p>
    To identify if two accounts have a common email, iterating over two accounts of the same name and checking each email can be costly. <br>
    A more efficient way involves visualizing the set of emails of each account as a graph, forming various connected components. Set of emails belonging to a person form a single node. Each mail can be placed under a set representing that the email belongs to that person. If an email is found to be already associated with some other person, a common email is found, which means all the emails in both the sets belong to a single person and thus, merging of accounts(sets) must be done.
    </p><h6>How to handle merging of accounts?</h6>
    The data structure that is the best fit when it comes to handling merge/union operation is <strong>Disjoint Set</strong>. Hence, whenever the two sets(accounts) are found to have a common email, the merge operation can be performed in constant time. 
    <h6>Understanding:</h6> 
    To store the mails belonging to a single person, a hashmap can be used which will provide constant look-up time which will be efficient to check if the mails already belonging to a person or not. 
<p></p>

<h3 id="solution-toc-approach">Approach:</h3>
<ol>
   <li>Initialize a DSU structure to keep track of connected components (emails belonging to the same person).</li>
   <li>Traverse through each account and its emails. For each email, if it's seen for the first time, map it to the current account index. If the email has been seen before, union the current account index with the previously mapped account index.</li>
   <li>Create a list to collect emails for each connected component.</li>
   <li>Traverse the email-to-node mapping to collect all emails under their ultimate parent node.</li>
   <li>For each component, sort the emails and prepend the owner's name. Collect all the accounts and sort them by name.</li>
</ol>

<h3 id="solution-toc-dry-run">Dry run:</h3>

<h4>Example 1:</h4></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1787806739_9tufnQSn.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland"><span class="ImageSlider-module__5oY_MW__pagination">1 / 2</span></div><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div></div></div></div></div></div></div></div><div data-article-segment="html-2" class="ArticleParser-module__R__VNG__article"><h4>Example 2:</h4></div><div><div class=""><div class="ImageSlider-module__5oY_MW__container"><div class="ImageSlider-module__5oY_MW__stage"><img alt="Image 1" draggable="false" loading="lazy" decoding="async" data-nimg="fill" class="ImageSlider-module__5oY_MW__image" src="https://static.takeuforward.org/content/1787806795_aOFjI6Nt.webp" style="position: absolute; height: 100%; width: 100%; inset: 0px; color: transparent;"></div><div class="ImageSlider-module__5oY_MW__controlBar"><div class="ImageSlider-module__5oY_MW__controlIsland"><span class="ImageSlider-module__5oY_MW__pagination">1 / 2</span></div><div class="ImageSlider-module__5oY_MW__controlIsland ImageSlider-module__5oY_MW__controlIslandGrow"><p class="ImageSlider-module__5oY_MW__controlCaption">Image 1</p></div><div class="ImageSlider-module__5oY_MW__controlIsland"><div class="ImageSlider-module__5oY_MW__controlActions"><div class="flex items-center"><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div><div class="flex h-3 shrink-0 items-center"><div class="shrink-0 bg-border my-auto mx-1 self-stretch" role="separator" aria-orientation="vertical" style="width: 1px; height: 100%;"></div></div></div></div></div></div></div></div></div><div data-article-segment="html-3" class="ArticleParser-module__R__VNG__article">

<h3 id="solution-toc-solution">Solution:</h3></div><div><div class="code-viewer-module__f5DVea__container"><div class="code-viewer-module__f5DVea__wrapper" style="--code-viewer-surface: var(--color-bg-4); --code-viewer-editor-surface: var(--color-bg-4);"><div class="code-viewer-module__f5DVea__header_wrapper"></div></div></div></div><div data-article-segment="html-trailing" class="ArticleParser-module__R__VNG__article"><h4>Complexity Analysis:</h4>
<p><strong>Time Complexity: O(N+E) + O(E*4ɑ) + O(N*(ElogE + E))</strong> (where E = no. of emails) <br>
    </p><ul>
        <li>Visiting all the emails takes O(N+E) time.</li>
        <li>In the worst case, all the accounts can be merged taking O(E*4ɑ) time.</li>
        <li>All the emails to the result list and Sorting the emails take O(N*(ElogE + E)) times.</li>
    </ul>
<p></p>

<p><strong>Space Complexity: O(N+E)</strong> </p><ul>
    <li>The hashmap will store all the emails taking O(E) space.</li>
    <li>The disjoint set data structure uses parent and size/rank arrays taking O(N) space.</li>
    <li>The resulting list will take up O(E) space.</li>
</ul>
<p></p></div>

---

## Solutions

### [solution1.java](./solution1.java)
- **Language:** Java

---
*Auto-committed via [SyncCodeX Extension](https://github.com)*
