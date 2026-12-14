# Divide, solve, then account for combining

## Central idea

Reduce a problem to smaller answers and combine them. Some algorithms solve two independent halves. Others need only one smaller answer and reuse it. The number of calls and the combine work both belong in the cost, even when recursion looks balanced.

## Why it works

For merge sort, each half is sorted recursively. Repeatedly selecting the smaller front value builds a sorted combined range. Every source item is emitted once during that merge.

## Recognition clues

Smaller answers determine the current answer through a proved combine rule. Merge sort needs both independent halves. Powering needs one half-power twice, so it should compute it once. A balanced shape alone does not establish the amount of work.

## Preconditions

For the merge example below, ranges are half-open [from,to). A shared buffer is large enough for the input. The base case covers zero or one item. Do not allocate overlapping mutable subproblems that overwrite unread input.

## Typical problem types

Merge sorting, balanced reductions, recursive geometric algorithms and repeated squaring. Their recurrences differ because the number of necessary calls and the combine work differ.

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

Sorting [7,2,5,1] gives halves [7,2] and [5,1]. They become [2,7] and [1,5]. Merging reads front values to produce [1,2,5,7].

## Step-by-step dry run

At the final merge choose 1 from the right, 2 from the left, 5 from the right, then copy the remaining 7. Each range is copied back only after its buffered merge is complete.

## Pattern-specific diagram

![Diagram: divide and conquer analysis](diagrams/divide-and-conquer-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["input<br/>7,2,5,1"] --> B["split ranges<br/>7,2 and 5,1"]
 B --> C["sorted half-answers<br/>2,7 and 1,5"]
 C --> D["merge front values<br/>1 then 2 then 5 then 7"]
 D --> E["combined range<br/>1,2,5,7"]
```

</details>

[Editable source](diagrams/divide-and-conquer-analysis.mmd).

## Complexity

For the merge example, T(n)=T(floor(n/2))+T(ceil(n/2))+Theta(n), hence Theta(n log n) for growing n. The shared buffer is O(n); active recursion frames use O(log n). The public method also returns an O(n) copy.

## Common variants

Binary search follows one half instead of solving both. Divide-sum solves both halves with constant combine work and therefore takes linear total time, not n log n.

## Common mistakes

Counting recursion depth as total runtime, omitting copy-back work, or charging a full new buffer at every node when the implementation reuses one.

## Failure conditions

If subproblems overlap heavily, plain recursion repeats work and memoisation may fit better. An expensive combine stage can erase any hoped-for speedup.

## Alternative patterns

Use iterative heap sort when a constant-workspace sort is required. Use a direct linear reduction when splitting adds no useful structure.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/sort-an-array.md).

## Powers: solve one half and reuse it

The Fast Exponentiation source row maps to this same literal pattern label. Its subproblem structure is different from merge sort. For e=2k, square the single answer for exponent k. For e=2k+1, square that answer and multiply by the base once more. The induction starts at exponent zero with the identity. The modulo version uses canonical residues and safe bounded multiplication:

```java
  private static int modNonnegative(int base, long exponent, int modulus) {
    if (exponent == 0) return 1 % modulus;
    int half = modNonnegative(base, exponent / 2, modulus);
    int square = ModularArithmetic.multiply(half, half, modulus);
    return (exponent & 1) == 0 ? square : ModularArithmetic.multiply(square, base, modulus);
  }
```

This is the exact private helper from [PowerPatterns.java](../03-basic-mathematics/src/main/java/atlas/math/PowerPatterns.java). Its public wrapper rejects a negative exponent and normalizes a signed-long base under a positive int modulus. It is not a standalone entry point. Read the [full binary-exponentiation guide](binary-exponentiation.md) for the iterative template, recognition conditions, numeric width, edge cases and practice.

For 3^13 modulo 17, the call chain is 13, 6, 3, 1, 0. Returning residues are 1, 3, 10, 15, 12 in reverse call order. There are five helper calls, not two calls per level. The recurrence is T(e)=T(floor(e/2))+O(1), giving O(log(e+1)) fixed-width time and stack space. Merge sort still has two recursive halves and a linear merge; this new context does not change its earlier analysis.

![Diagram: divide and conquer exponentiation](diagrams/divide-and-conquer-exponentiation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["power 3^13 mod 17<br/>one call at e=6"] --> B["e=6<br/>one call at e=3"]
 B --> C["e=3<br/>one call at e=1"]
 C --> D["e=1<br/>base call e=0"]
 D --> E["return residues<br/>1, 3, 10, 15, 12"]
```

</details>

[Editable powering source](diagrams/divide-and-conquer-exponentiation.mmd).

If half is recomputed twice, the recurrence becomes T(e)=2T(floor(e/2))+O(1), which is linear in e rather than logarithmic. At e=13 the duplicated helper tree has 31 calls instead of five. A logarithmic depth can coexist with much more total work. Store and reuse the answer.

The same half-power identity explains a double implementation, but actual floating operations round. Negative double exponents use a reciprocal and a widened int magnitude. Negative modular exponents are rejected unless a separate inverse algorithm and its preconditions are provided. See [Pow(x, n)](../problem-sets/powx-n.md), [Count Good Numbers](../problem-sets/count-good-numbers.md) and the [iterative/recursive comparison](../comparisons/iterative-vs-recursive-binary-power.md). If all outputs must be enumerated or the combine operation loses required information, this scalar power reduction is not a substitute for that work.

## Related patterns

[Related reasoning guide](recursion-tree-analysis.md).

[Mathematics topic](../03-basic-mathematics/README.md) | [Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
