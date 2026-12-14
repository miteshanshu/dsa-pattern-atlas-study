# Best, Average & Worst Case

## Central idea

Best, average and worst cases select different cost functions over inputs of the same size. Asymptotic notation then describes the growth of whichever function was selected.

## Why this concept exists

Early-exit algorithms can behave very differently on equally long inputs. A useful analysis names the favourable case, the hard case and any probability assumptions instead of hiding them behind the word average.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

For a fixed n, best case is the minimum input cost and worst case is the maximum. Average case is an expectation with respect to a specified distribution. Without that distribution, there is no single mathematical average to analyse.

### Input-Based Case Analysis

For a first-match scan on a nonempty array, an initial match costs one equality test. A last-position match or an absent target costs n. If the first matching position is uniformly distributed among n positions and the target is guaranteed present, expected tests are (1+2+...+n)/n=(n+1)/2.

If absence has probability q and successful first-match positions are uniform otherwise, E[C]=q*n+(1-q)*(n+1)/2. This formula states exactly what is being assumed. Duplicates or a bias toward initial positions can produce a different distribution.

Randomness can also belong to the algorithm rather than the input. Expected hash-table costs or randomised pivot choices need that separate model. Amortised analysis is different again: it bounds a whole sequence without assuming randomly distributed inputs.

## Visual explanation

![Diagram: 04 best average and worst case](../diagrams/04-best-average-and-worst-case.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph Cases["Separate cases for n = 4"]
 B["First-position match<br/>1 comparison"]
 C["Uniform present position<br/>mean 2.5 comparisons"]
 D["Last or absent target<br/>4 comparisons"]
 B ~~~ C
 C ~~~ D
 end
```

</details>

[Editable source](../diagrams/04-best-average-and-worst-case.mmd).

## Brute-force and improved approaches

A brute-force scan makes its case distinctions visible. A sorted binary search changes the search mechanism and its worst-case growth, but still has an immediate-match best case. It is not valid to reuse the linear scan average formula for binary search.

## Step-by-step working

Take [5,7,9,11]. Querying each present value once gives costs 1,2,3,4 and arithmetic mean 2.5. Adding an absent query changes the sample mean and does not establish a universal input distribution.

## Java implementation

```java
  public static ScanResult findFirst(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length; i++) {
      if (values[i] == target) return new ScanResult(i, i + 1);
    }
    return new ScanResult(-1, values.length);
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/BoundPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| target | first matching index | comparisons |
|---|---|---|
| 5 | 0 | 1 |
| 7 | 1 | 2 |
| 9 | 2 | 3 |
| 11 | 3 | 4 |
| 13 | none | 4 |

## Complexity analysis

Best-case runtime is Theta(1), worst-case Theta(n), and the stated uniform-success expected runtime is Theta(n). Each of these functions also has upper and lower bounds. Auxiliary space stays O(1). Empty input needs a separate present-target assumption because no present position exists.

## Problem-solving patterns

### Input-Based Case Analysis

Input-Based Case Analysis separates input selection from the bound notation. It makes both the data assumptions and the source of probability explicit. [Detailed guide](../../patterns/input-case-analysis.md).

## Edge cases

For n=1, a match and a miss both need one test. For n=0 no equality test occurs. Duplicate values require a distribution over first matches if that is the measured event.

## Common mistakes

Do not label Omega as best case or Big O as worst case by definition. Do not calculate an average by simply halving the maximum. A benchmark average depends on the sampled inputs and is not a probability proof.

## Practice problems

### Easy

- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/). Use the [increasing hints and original solution](../../problem-sets/contains-duplicate.md) to connect this note's reasoning to a concrete input/output contract.

- [Binary Search](https://leetcode.com/problems/binary-search/). Use the [increasing hints and original solution](../../problem-sets/binary-search.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Case first, bound second. An expectation needs a distribution. An amortised sequence guarantee is not a claim about random inputs.

## Interview questions

What distribution yields (n+1)/2? How does absence probability enter the calculation? Why can an algorithm have best-case O(1) and worst-case Omega(n) at the same time?

## Related concepts

[Big Theta](03-big-theta.md) | [Constant Complexity O(1)](05-constant-complexity-o-1.md)

[Topic index](../README.md) | [Repository root](../../README.md)
