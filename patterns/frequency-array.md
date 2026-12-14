# Frequency Array, let the value choose its counter

## Central idea

When every value lies in a small known domain, its value can name a counter directly. counts[v] records occurrences of v in the processed input prefix. It is not the input position's visit count. An occurrence taking the counter from one to two proves two distinct positions contain the same value.

This guide uses duplicate existence, not a list of every repeat. A boolean answer can stop at the first counter reaching two. A frequency table for another task may need to finish the scan and preserve larger counts; that task needs its own overflow and output reasoning.

## Recognition and preconditions

Use direct addressing only when the integer domain is explicit and manageable. The tested template accepts values in [0,domainSize). Negative domain size is rejected. Null is rejected. Every value is checked before allocating counts or returning a result. Empty input returns false, including an empty domain. A nonempty input cannot fit a zero-width domain.

Input remains unchanged. The caller supplies the domain rather than letting a maximum silently choose a potentially huge allocation. A tiny array with a billion-wide sparse domain is a poor fit. A signed-offset version needs checked subtraction/width arithmetic and a separate contract; it is not supplied here.

The entire validation pass is part of the checked method. [1,1,5] with domainSize=5 is invalid, even though an earlier pair repeats. A duplicate is a valid existence witness only after the method has met its promised domain policy.

## Template implementation

```java
  public static boolean byFrequency(int[] values, int domainSize) {
    Objects.requireNonNull(values, "values");
    if (domainSize < 0) throw new IllegalArgumentException("negative domain size");
    for (int value : values) {
      if (value < 0 || value >= domainSize) {
        throw new IllegalArgumentException("value outside dense domain");
      }
    }
    if (values.length < 2) return false;
    int[] counts = new int[domainSize];
    for (int value : values) {
      counts[value]++;
      if (counts[value] == 2) return true;
    }
    return false;
  }
```

Keep the compiled owning class and its validation helper. The template is checked as an exact excerpt of that source.

## Invariant and proof

After validation, every value is a safe counter index. Before consuming position r, counts[v] equals the number of occurrences of v before r, unless the method has already returned on a second occurrence. Initially all counters are zero, which matches the empty prefix.

Incrementing counts[current] accounts for exactly the new input position. If the result is two, the current position and an earlier position contain the same value. Returning true is therefore sound. If the loop finishes without a two, every accepted value appeared at most once. Returning false is complete.

The chosen boolean method never needs a counter above two. It returns as soon as any counter reaches two, so used counts cannot overflow. That fact belongs to this exact control flow. It would not justify an unchecked int counter in a general unbounded counting service.

## Detailed dry run

With [4,2,4,1] and domainSize=5, first validate all four values. Allocate five zero counters. The first 4 changes counts[4] to one. The 2 changes counts[2] to one. The next 4 changes counts[4] to two and settles true. The trailing 1 was checked for validity but need not be counted after the answer is known.

With [0,3,2,1] and the same domain, counters at zero, three, two and one each reach one. No counter reaches two, so the result is false. Zero and the highest legal domain endpoint are ordinary values; neither is a sentinel.

With [1,1,5] and domainSize=5, validation rejects 5 before allocating counters. Returning early on the second 1 would violate this method's all-input validation contract.

## Complexity and storage model

Let m be input length and D the supplied domain width. For m at least two, validation takes O(m), zero-initialization takes O(D), and counting takes at most O(m). Total time is O(m+D), with O(D) auxiliary storage. A repeat at the front cannot remove the earlier full validation or initialization cost.

For an accepted length zero or one, the method returns after validation without allocating counters. Its work is O(m+1), independent of a large unused domain. For larger inputs, a physically unreasonable D may fail allocation. A correct complexity expression is not a promise that every int-sized array can be allocated.

The input array is existing storage and is not modified. The count array is new storage even though no output array is returned. A fixed Java int is a machine word; this guide does not claim an arbitrary domain is constant-sized simply because its bound is stored in one int.

## Failure cases and alternatives

The official [Contains Duplicate](../problem-sets/contains-duplicate-membership.md) domain includes negative values and a broad numeric span. HashSet is a better general fit than direct allocation for every possible value. [HashSet membership](hash-set-membership.md) stores consumed distinct values instead of the full domain, with expected operation costs conditional on suitable hash dispersion.

Do not allocate max+1 without checking sign, width and feasibility. Do not assume a small input length makes its value domain small. Do not use counts[inputPosition] when the invariant needs counts[value]. Do not omit full validation if the method promises to reject every out-of-domain input before reporting a result.

[Conditional Floyd](floyd-index-successor.md) uses a different compact-domain property: values are legal successors and the reachable cycle entry has two distinct predecessors. It does not maintain multiplicities, list all repeats or replace a general frequency table.

![Diagram: frequency array invariant](diagrams/frequency-array-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before read r: counts encode consumed prefix"] --> B["Validate full domain before this loop"]
 B --> C["Consume current value v once"]
 C --> D["Increment counts at v"]
 D --> E["Count 2 witnesses an earlier equal position"]
 E --> F["Otherwise advance r; keep prefix invariant"]
```

</details>

[Editable diagram source](diagrams/frequency-array-invariant.mmd).

## Practice and revision

[Duplicate Numbers](../04-arrays/notes/10-duplicate-numbers.md) compares dense counts, a set and constrained Floyd. Official [Contains Duplicate](../problem-sets/contains-duplicate-membership.md) is the broad-domain contrast, while [Find the Duplicate Number](../problem-sets/find-the-duplicate-number.md) requires constant auxiliary space and therefore does not accept a count array as its final solution.

Why does a counter reaching two prove distinct positions? Each increment comes from one newly consumed position. Why does no two after a full scan prove distinctness? Every accepted value's total count is at most one. Why is domain initialization in the time bound? All D counters begin at zero before they can represent the empty prefix. Why validate after an earlier possible duplicate? The contract rejects invalid input as a whole.

[Comparison](../comparisons/duplicate-membership-vs-cycle-entry.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
