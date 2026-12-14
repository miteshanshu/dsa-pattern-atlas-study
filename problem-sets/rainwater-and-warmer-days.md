# Rainwater and first warmer days, practice the boundary meaning

The exercises share directional evidence, but they ask for different outputs. Read the hints before the solutions. All titles, public problem numbers, difficulty, free access, complete statements, Java signatures and official examples were checked on 23 November 2026. No personal solve or online acceptance is claimed.

## Easy warm-up, Replace Elements with Greatest Element on Right Side

[Official 1299](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/), Easy. The existing [complete solution and increasing hints](replace-elements-with-greatest-element-on-right-side.md) are reused unchanged. Both official examples were freshly rechecked through the existing compiled implementation, including same-array ownership.

The exercise asks for the greatest original value strictly after each index and minus one at the final index. The official input is positive and nonempty. Save each original value before overwriting it; emit the previous suffix summary before extending it. The existing library also handles empty and full-int arrays by separating a real maximum from the output sentinel.

This is a useful introduction to [Prefix-Suffix Maximum](../patterns/prefix-suffix-maximum.md), not another rainwater volume solution. Rainwater uses inclusive ranges and preserves input. Replacement uses a strict suffix and caller-visible writes. Those differences matter more than the shared word maximum.

## Medium, Daily Temperatures

[Official 739](https://leetcode.com/problems/daily-temperatures/), Medium, free. Return how many days each position must wait for a strictly warmer temperature. Return zero if no such future day exists. The current official domain has one through 100,000 temperatures, each between 30 and 100. The Java judge method is `int[] dailyTemperatures(int[] temperatures)` on an ordinary Solution instance.

The examples are `[73,74,75,71,69,72,76,73]` giving `[1,1,4,2,1,1,0,0]`, `[30,40,50,60]` giving `[1,1,1,0]`, and `[30,60,90]` giving `[1,1,0]`.

Recognition starts with first, future and strictly warmer. A suffix maximum only answers whether some warmer day exists; it does not give the first one's distance. A left-to-right pending-index stack can resolve earlier days when their first warmer value arrives. This is the [Monotonic Stack](../patterns/monotonic-stack-basins.md) idea with a different output invariant from basin layers.

### Increasing hints

1. A direct method scans future days until the first warmer one. What work repeats?
2. Keep earlier days that still have no answer. What ordering do their temperatures have?
3. A new hotter day can resolve every shorter pending temperature it exposes.
4. Store indices so the answer is currentDay-earlierDay. Do not pop on equality.

## Hard, Trapping Rain Water

[Official 42](https://leetcode.com/problems/trapping-rain-water/), Hard, free. Each nonnegative bar has width one. Return total trapped water. Current length is one through 20,000 and heights are zero through 100,000. The instance Java signature is `int trap(int[] height)`.

Official example one is `[0,1,0,2,1,0,1,3,2,1,2,1]` giving six. Example two is `[4,2,0,3,2,5]` giving nine. The first complete depth profile is `[0,0,1,0,1,2,1,0,0,1,0,0]`. It is not the shortened, misaligned trace seen in one external discussion.

### Increasing hints

1. Before finding a basin, ask how much water can sit above one bar.
2. The lower of the greatest wall on each side limits that level.
3. Retain inclusive prefix and suffix maxima to remove repeated scans.
4. For constant-space total, compare processed outside maxima and prove which boundary column is final. For a stack, add only the new layer after a pop exposes its left wall.

Stop here if you want to implement both problems first. The next sections are separate original explanations and complete compiled sources.

## Solution for Daily Temperatures

The brute method scans future indices and stops at the first strictly greater value. In the worst case of equal or decreasing values, it makes a quadratic number of comparisons. It uses constant working state beyond the returned array.

The stack keeps unresolved indices in increasing index order with non-increasing temperatures. When a hotter current day pops an earlier index, none of the intervening days was hotter than that earlier day; otherwise it would already have been popped. The current day is therefore the first valid future day, and the distance is exact. Each popped index is removed forever. Remaining indices at the end have no future warmer day and keep zero.

Equality cannot settle an index. For `[5,5,6]`, the first five needs two days and the second needs one. Popping the first at the equal five would report a wrong one-day answer. Indices rather than temperatures supply distances. Comparing full-int temperatures does not require subtracting them, avoiding overflow in a difference comparison.

The optimized method takes O(n) time because each index is pushed once and popped at most once. It uses O(n) auxiliary stack storage plus the returned n-slot array. The broader library accepts empty and arbitrary int temperatures, rejects null and preserves caller input. The official narrower domain is unchanged.

```java
package atlas.arrays;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Transfers the unresolved-index stack idea to the first strictly warmer future day. */
public final class WarmerDays {
  private WarmerDays() {}

  /** Full-int temperatures are allowed. The result is fresh and the input is unchanged. */
  public static int[] firstWarmer(int[] temperatures) {
    Objects.requireNonNull(temperatures, "temperatures");
    int[] waits = new int[temperatures.length];
    Deque<Integer> pending = new ArrayDeque<>();
    for (int day = 0; day < temperatures.length; day++) {
      while (!pending.isEmpty() && temperatures[day] > temperatures[pending.peek()]) {
        int earlier = pending.pop();
        waits[earlier] = day - earlier;
      }
      pending.push(day);
    }
    return waits;
  }

  /** Repeated future scans, a separate O(n squared) correctness baseline. */
  public static int[] firstWarmerBrute(int[] temperatures) {
    Objects.requireNonNull(temperatures, "temperatures");
    int[] waits = new int[temperatures.length];
    for (int day = 0; day < temperatures.length; day++) {
      for (int later = day + 1; later < temperatures.length; later++) {
        if (temperatures[later] > temperatures[day]) {
          waits[day] = later - day;
          break;
        }
      }
    }
    return waits;
  }
}
```

This complete class is [WarmerDays.java](../04-arrays/src/main/java/atlas/arrays/WarmerDays.java). Its ordinary-instance adapter follows. Include that compiled core dependency when running this adapter; a bare judge editor does not know the repository's package. To submit manually, the developer must inline the called method and imports or use a supported multi-file environment. No submission has been made.

```java
package atlas.arrays.adapters.warmerdays;

/** Ordinary instance judge entry; include the linked core dependency. */
public class Solution {
  public int[] dailyTemperatures(int[] temperatures) {
    return atlas.arrays.WarmerDays.firstWarmer(temperatures);
  }
}
```

[Adapter source](../04-arrays/src/main/java/atlas/arrays/adapters/warmerdays/Solution.java). The separate javac harness compiled the core and adapter without Maven and passed all three official examples.

## Solution for Trapping Rain Water

The [source note](../04-arrays/notes/23-trapping-rain-water.md) includes the complete RainWater class, quadratic baseline, all three mapped optimized methods and proof. The [prefix/suffix guide](../patterns/prefix-suffix-maximum.md) proves the inclusive formula. The [two-pointer guide](../patterns/rainwater-two-pointers.md) proves processed-maximum branch safety. The [stack guide](../patterns/monotonic-stack-basins.md) and [complete layer trace](../worked-examples/rainwater-layer-accounting.md) explain widths, zero-depth plateaus and disjoint horizontal additions.

The ordinary adapter uses the constant-space two-pointer method. The library total is long, while the official return is int. Under current official bounds, the maximum is `(20,000-2)*100,000 = 1,999,800,000`, reached by maximal endpoints and zero interior. It fits int. The checked conversion makes broader library overflow explicit rather than truncating it.

```java
package atlas.arrays.adapters.rainwater;

/** Ordinary instance judge entry; include the linked core dependency. */
public class Solution {
  public int trap(int[] height) {
    return Math.toIntExact(atlas.arrays.RainWater.twoPointers(height).volume());
  }
}
```

[Adapter source](../04-arrays/src/main/java/atlas/arrays/adapters/rainwater/Solution.java). Include [RainWater.java](../04-arrays/src/main/java/atlas/arrays/RainWater.java) as the core dependency. The separate javac harness passed both official examples. The complete core source is not repeated here, so the main source note remains its single full-fence owner.

## A diagram for the contract split

![Diagram: rainwater and warmer days](diagrams/rainwater-and-warmer-days.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Directional boundary question<br/>Name the exact output first"] --> B["1299, Easy<br/>Strict-right maximum values<br/>Mutate and return original array"]
 B --> C["739, Medium<br/>First strictly warmer future index<br/>Return waiting distances"]
 C --> D["42, Hard<br/>Water over fixed unit-width terrain<br/>Return total volume"]
 D --> E["These are different contracts<br/>Inclusion, equality, geometry and ownership differ"]
 E --> F["Reuse reasoning only when the state<br/>means the same thing"]
```

</details>

[Editable source](diagrams/rainwater-and-warmer-days.mmd).

## Verification and review questions

Two clean whole-atlas Java 17 builds pass 757 JUnit methods, 487 Arrays and 16 new, with zero failures, errors or skips. Rainwater tests enumerate 21,845 quaternary arrays through length seven against an independent unit-cell oracle. Warmer-day tests enumerate 9,841 ternary arrays through length eight. Each has 700 seeded full-int cases. Tests include no mutation, strict equality, empty/null/invalid domains, maximal official inputs, long-before-product overflow and exact scan/push/pop counts. Five new official examples pass through two independently compiled adapters; two existing Easy examples also pass with ownership checks.

Why does a suffix maximum not identify the first warmer day? Why can the same equal-height stack policy not be explained identically for both outputs? Which returned object aliases input for Easy1299? Why is the official rainwater int safe while a four-bar library case needs long? State auxiliary storage separately from returned storage. Explain which hypothesis breaks in two-dimensional terrain.

Return to [Arrays](../04-arrays/README.md), [pattern recognition](../PATTERN-RECOGNITION.md) or the [repository root](../README.md). These transfer exercises support only source row 04.23. They do not complete later Stack, temperature, container or two-dimensional source rows.
