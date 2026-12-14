# Practise exact matching before changing the postcondition

[Repository](../README.md) · [Iterative search](../06-searching-algorithms/notes/03-iterative-binary-search.md)

The direct practice task is [704 Binary Search](https://leetcode.com/problems/binary-search/), free Easy when checked on 24 November 2026 against its full official statement and current native metadata. It asks for a target's index in an ascending unique array, or -1, with logarithmic runtime. Its Java method is `public int search(int[] nums, int target)`.

## Official domain and why the pattern fits

Array length is 1..10000. Every value and target is strictly greater than -10000 and strictly less than 10000. Values are unique and ascending. The statement supplies the order guarantee, so the ordinary judge implementation does not rescan the input before each search.

A failed middle comparison rules out one side. The remaining candidates shrink by at least half. There is no first-duplicate question because uniqueness is guaranteed. The generic range library intentionally supports empty selected ranges and duplicate values, but those extensions are not claims about 704's domain.

![Diagram: Direct exact-match practice](diagrams/iterative-binary-search-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
%%{init: {"themeVariables":{"fontSize":"24px"},"flowchart":{"padding":24,"wrappingWidth":320}}}%%
flowchart TD
 A["704 Binary Search
Ascending unique array"] --> B["Choose one candidate interval
Keep all possible matches"]
 B --> C["Middle equality
Return its original index"]
 C --> D["Failed comparison
Exclude the impossible side"]
 D --> E["No candidates remain
Return minus one"]
 E --> F["Verify examples and boundaries
Local checks are not
online acceptance"]
```

</details>

## Hints in increasing detail

1. Write the return contract before the loop. An absent target is -1, not the coordinate where it could be inserted.
2. Select one candidate convention. If high is included, a singleton still needs a probe. If high is excluded, equality of bounds means no candidates remain.
3. A middle value smaller than target rules out every earlier selected index too. The next low must pass middle. For a greater value, make high exclude middle under your chosen convention.
4. Compute the midpoint from the distance between nonnegative bounds. Compare values directly rather than subtracting target from a value.

The [separate original solution](../solutions/iterative-binary-search-704.md) uses a half-open exact-match loop. The [standalone adapter](../06-searching-algorithms/judge/iterative-binary-search/Solution.java) has no project package or helper dependency. The [checked wrapper](../06-searching-algorithms/src/main/java/atlas/searching/IterativeBinarySearchJudge.java) is for local full-domain validation and therefore costs linear time before search.

## Worked statement examples

For nums [-1,0,3,5,9,12], target 9, the half-open loop starts [0,6), probes middle 3, value 5, then [4,6), middle 5, value 12, then [4,5), middle 4, value 9. Return 4. For target 2, it probes 3, then 1, then 2, empties the candidates and returns -1. Every step can be explained using inequalities, not only final outputs.

## What is and is not claimed

The source-specific library tests compare both interval conventions with an independent linear scan over selected ranges, including cases outside 704's official domain. Standalone judge validation compiles only Solution and an independent harness, checks all selected distinct short arrays and targets, both statement examples and maximum length. Passing local checks does not mean an online submission was accepted.

No Medium or Hard problem is inserted merely to fill a heading. Lower Bound, Upper Bound, First and Last Occurrence, Search Insert Position and rotated search are later source entries with different proof obligations. Complete this exact-match task by explaining guard, updates, termination and miss handling, not by counting unrelated problem links.
