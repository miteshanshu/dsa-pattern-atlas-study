# Prefix-Suffix Maximum, retain the two summaries a column needs

## Central idea

Neighboring columns need heavily overlapping maxima. Recomputing both ranges for every column wastes work. A prefix maximum extends the summary on its left by one value. A suffix maximum does the same from the right. Once both arrays exist, the original position can combine them in constant time.

This is a maximum operation, not a prefix sum. There is no subtraction that removes an arbitrary interval from a prefix maximum. For example, knowing that the maximum of `[9,2,3]` is nine and the earlier prefix maximum is also nine does not recover the maximum of `[2,3]`. The useful structure here is two directional summaries around each position.

## Recognition and preconditions

Look for outputs that depend on the best value somewhere before and somewhere after the same index. Adjacent outputs should share most of those ranges. Decide whether each range includes the current index before writing a recurrence.

Rainwater uses inclusive maxima. The separately solved Easy [right-side replacement](../problem-sets/replace-elements-with-greatest-element-on-right-side.md) uses a strict suffix and deliberately changes the caller's array. Neither inclusion nor ownership transfers automatically. Rainwater requires nonnegative unit-width heights, preserves input, rejects null/negatives and allows emptiness. The methods assume no concurrent mutation.

## Construction and proof

For nonempty input, the first prefix entry is the first height. Each next entry is max(previous prefix,height[i]). If the previous entry summarizes exactly indices zero through i-1, adding i gives exactly zero through i. Induction proves every prefix entry. The reverse recurrence proves the suffix entries symmetrically. Our implementation seeds a scalar maximum with zero, valid under the nonnegative domain, and applies the same recurrence at every index including endpoints.

At i, both summaries include height[i], so neither can be smaller than the bar. The smaller summary is the highest level that cannot escape either side. Subtracting the bar gives its depth. Adding each column once counts disjoint vertical strips. This proves the total without a basin-detection heuristic.

![Diagram: prefix suffix maximum](diagrams/prefix-suffix-maximum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original heights<br/>4, 2, 0, 3, 2, 5"] --> B["Forward inclusive maxima<br/>4, 4, 4, 4, 4, 5"]
 A --> C["Backward inclusive maxima<br/>5, 5, 5, 5, 5, 5"]
 B --> D["At the same original index<br/>Take the smaller maximum"]
 C --> D
 D --> E["Subtract original height<br/>0, 2, 4, 1, 2, 0"]
 E --> F["Add non-overlapping columns<br/>Total 9"]
```

</details>

[Editable source](diagrams/prefix-suffix-maximum.mmd).

## Template implementation

```java
  public static Work prefixSuffix(int[] heights) {
    validate(heights);
    int n = heights.length;
    if (n == 0) return new Work(0, 0, 0, 0);
    int[] left = new int[n];
    int[] right = new int[n];
    int maximum = 0;
    for (int i = 0; i < n; i++) {
      maximum = Math.max(maximum, heights[i]);
      left[i] = maximum;
    }
    maximum = 0;
    for (int i = n - 1; i >= 0; i--) {
      maximum = Math.max(maximum, heights[i]);
      right[i] = maximum;
    }
    long volume = 0;
    for (int i = 0; i < n; i++) volume += Math.min(left[i], right[i]) - heights[i];
    return new Work(volume, 3L * n, 0, 0);
  }
```

The excerpt is the exact method from [RainWater](../04-arrays/src/main/java/atlas/arrays/RainWater.java). Keep its class, Work record and validation helper. It is not a standalone file. The [full source note](../04-arrays/notes/23-trapping-rain-water.md) embeds the complete compiled class and run commands.

For `[4,2,0,3,2,5]`, forward maximum starts at zero, rises to four, stays four through index four, then becomes five. The reverse pass first sees five and never changes it. At indices zero through five, the smaller maxima are four, four, four, four, four and five. Subtract original heights to get zero, two, four, one, two and zero. The sum is nine.

For `[5,4,1,2]`, suffix maxima are five, four, two and two. The low right wall matters at index two, where depth is only one. A global maximum copied to both sides would give a false level of five. Every stored summary must mean its stated range, not merely some maximum found elsewhere.

## Complexity, outputs and variants

Two arrays plus three n-step passes give Theta(n) time and Theta(n) auxiliary space. Validation adds n checks. Work.scans records 3n algorithm visits, not all loads/stores. Empty input returns before allocating the two arrays. The total is long while each maximum and depth fits int.

If I need every water depth, [waterByColumn](../04-arrays/src/main/java/atlas/arrays/RainWater.java) stores the suffix array and uses one running prefix maximum to fill a fresh result array. It still uses O(n) auxiliary space beyond the returned n depths. Output storage is reported separately rather than hidden. If only the total is needed, [two pointers](rainwater-two-pointers.md) can avoid both arrays.

A strict suffix summary writes the old summary before extending it with the current original value. An inclusive summary extends first. That order is why the Easy warm-up must not be pasted unchanged into this formula. A separate validity flag or actual-value seed is needed if a general maximum problem permits arbitrary negative values. This rainwater implementation rejects that different terrain domain.

## Mistakes, alternatives and practice

Do not sort the bars, overwrite heights before the final pass, reverse only the suffix array without restoring index alignment, or call a maximum recurrence a prefix sum. A prefix maximum cannot answer an arbitrary range by subtracting two entries. A strict-right sentinel of minus one has no meaning as a real wall. The first and last rainwater depths are zero by the inclusive formula itself.

Start with existing Easy [1299](../problem-sets/replace-elements-with-greatest-element-on-right-side.md), then direct Hard [42](../problem-sets/rainwater-and-warmer-days.md). Medium [739](../problem-sets/rainwater-and-warmer-days.md) provides the different first-future-greater output that motivates a stack instead of global suffix maxima. A suffix maximum can prove some warmer day exists, but cannot identify the first one's index by itself.

Why do the two recurrences preserve exact ranges? What changes if the current bar is excluded? Why does a global maximum fail on one side? What output requirement makes arrays more useful than a constant-space total? Compare [columns versus layers](../comparisons/rainwater-columns-vs-layers.md) and return to [Arrays](../04-arrays/README.md) or the [repository root](../README.md). Only source row 04.23 is under review; later Prefix-Suffix Maximum occurrences stay unfinished.
