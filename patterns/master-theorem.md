# Match the recurrence before using the Master Theorem

## Central idea

The classic Master Theorem solves a specific balanced recurrence family. It compares the nonrecursive work with the growth supplied by the recursive leaves.

## Why it works

For T(n)=aT(n/b)+f(n), with fixed a>=1 and b>1, let d=log_b(a). Leaf growth is n^d. Comparing f(n) with that benchmark tells whether leaves, evenly spread levels or root-heavy work dominate.

## Recognition clues

All recursive children have the same constant-factor size reduction and the same recurrence, with a positive eventual nonrecursive work function.

## Preconditions

Case 1 requires f(n)=O(n^(d-epsilon)) for some epsilon>0. Case 2 in the classic form requires f(n)=Theta(n^d). Case 3 requires f(n)=Omega(n^(d+epsilon)) and regularity a*f(n/b)<=c*f(n) for some fixed c<1 eventually.

## Typical problem types

Balanced merge sorting, binary search and constant-combine balanced reductions. Ordinary floor/ceiling variants need the usual stable bounds, not an arbitrary oscillating cost.

## Template implementation

```java
  private static void mergeRange(int[] values, int[] buffer, int from, int to) {
    if (to - from < 2) return;
    int middle = from + (to - from) / 2;
    mergeRange(values, buffer, from, middle);
    mergeRange(values, buffer, middle, to);
    int left = from, right = middle, write = from;
    while (left < middle && right < to)
      buffer[write++] = values[left] <= values[right] ? values[left++] : values[right++];
    while (left < middle) buffer[write++] = values[left++];
    while (right < to) buffer[write++] = values[right++];
    System.arraycopy(buffer, from, values, from, to - from);
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/SearchAndSortPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

Merge sort has a=2,b=2,d=1 and f(n)=Theta(n). Classic case 2 gives Theta(n log n). A balanced sum has f(n)=Theta(1), fits case 1 and gives Theta(n).

## Step-by-step dry run

Read the code: two half-size calls, then a merge and copy-back over the full range. Choose d=1, compare linear local work to n^1, and select the matching middle case.

## Pattern-specific diagram

![Diagram: master theorem](diagrams/master-theorem.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["T(n) = 2 T(n/2) + Theta(n)"] --> B["a 2; b 2; d 1"]
 B --> C["local work matches n to power d"]
 C --> D["classic case 2"]
 D --> E["Theta(n log n)"]
```

</details>

[Editable source](diagrams/master-theorem.mmd).

## Complexity

The three classic conclusions are Theta(n^d), Theta(n^d log n), and Theta(f(n)), respectively. Stack and output space still need separate analysis. The theorem solves a runtime recurrence, not every resource automatically.

## Common variants

An extended middle case handles f(n)=Theta(n^d log^k n) for fixed k>=0. Borderline functions such as n^d/log n need another applicable extension or a direct sum; do not force them into classic case 1.

## Common mistakes

Omitting epsilon separation, skipping case-three regularity, or treating T(n)=2T(n-1)+1 as though the children had size n/2.

## Failure conditions

Unequal reductions such as T(n/2)+T(n/3)+n, subtractive decreases and data-dependent child counts do not match this classic statement.

## Alternative patterns

Use a recursion tree, substitution or a theorem that actually covers the recurrence. Check the resulting bound against the original equation and base cases.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/sort-an-array.md).

## Related patterns

[Related reasoning guide](recurrence-relations.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
