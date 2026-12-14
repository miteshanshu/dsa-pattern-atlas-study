# Partitioning, settle a category before moving the boundary

[Arrays](../04-arrays/README.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)

## Central idea

A binary partition rearranges a sequence so that every predicate-true value comes before every predicate-false value. The returned boundary separates those regions. It says nothing about numeric sorting, alternating categories or relative order unless the contract adds that rule. Empty groups are valid.

## Why it works

I keep the meaning of each region visible. In the scan/write version below, `[0,write)` contains negatives, `[write,read)` contains nonnegatives, and `[read,n)` is unread. When a negative arrives, exchanging it with write extends the negative region. A displaced nonnegative goes into the already-read middle. Since write<=read, unread originals are safe. When a nonnegative arrives, it simply joins the middle. Read advances in both cases, so termination leaves no unknown values.

## Recognition clues and preconditions

Look for a yes/no category test, a request to group rather than sort, and permission to rearrange. The predicate must give a consistent answer during the call. The array must be nonnull; mutation must be allowed. This fixed-int template reads `value < 0`, so zero is in the false group. It does not call an arbitrary stateful predicate or promise behavior when another thread edits the array.

Typical uses include separating selected items, evens from odds, and negative from nonnegative values. A partition is also a step inside selection and sorting algorithms, but this guide does not implement or complete those later source entries. A pivot-equality three-way partition needs an additional region.

The full compiled class is [BinaryPartitions](../04-arrays/src/main/java/atlas/arrays/BinaryPartitions.java). This exact method belongs inside that class with its Objects import. It is not a standalone Java file.

## Template implementation

```java
  /** Same-direction partition. Zero belongs to the nonnegative group. */
  public static int negativesFirstInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int write = 0;
    for (int read = 0; read < values.length; read++) {
      if (values[read] < 0) {
        int saved = values[write];
        values[write++] = values[read];
        values[read] = saved;
      }
    }
    return write;
  }
```

This returns the number of negative values. It may return 0 or n, so treating the boundary as a guaranteed element index is unsafe. A self-swap when read==write is harmless.

## Worked example and step-by-step dry run

Start `[1,-1,2,-2]`, write 0. At read 0 the 1 stays in the middle. At read 1 swap -1 into index 0: `[-1,1,2,-2]`, write 1. At read 2 leave 2 in the middle. At read 3 swap -2 into index 1: `[-1,-2,2,1]`, write 2. Return 2. Both negative values kept encounter order; 1 and 2 did not. That is why full stability is not claimed.

![Diagram: binary-partition-frontier](diagrams/binary-partition-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before scan: negative prefix | nonnegative middle | unread suffix"] --> B["read is negative: swap read with write"]
 B --> C["Extend negative prefix; increment write"]
 A --> D["read is zero or positive: keep middle"]
 C --> E["Always increment read<br/>write never exceeds read"]
 D --> E
 E --> F["At end: boundary is write<br/>Other-group encounter order is not promised"]
```

</details>

[Editable source](diagrams/binary-partition-frontier.mmd).

## Complexity

Read visits each of n positions exactly once, performing at most one constant-size swap per position. Runtime is Theta(n+1), including empty-call overhead. Only write, read and one saved int are needed, so auxiliary storage is O(1). Already grouped input still makes a complete pass. The result aliases the caller's original storage because the method mutates it.

## Common variants

The [main lesson](../04-arrays/notes/31-rearrange-by-sign-parity.md) also implements inward pointers. Its invariant has a settled true prefix, unknown middle and settled false suffix. An exchanged incoming item remains unknown and must be rechecked. A stable output-buffer variant first counts the true group and then writes both groups in read order. That takes O(n) output storage. A repeated stable rotation needs no output array but can take O(n^2) time.

Stability means preserving order inside both groups. The simple buffered method is not a proof that all linear stable constant-workspace algorithms are impossible. More advanced methods exist under specific computation models. They are not hidden implementations of this basic swap template.

## Common mistakes and failure conditions

Do not classify zero inconsistently. Do not move both inward boundaries after every swap. Do not test only that categories are in order; compare multisets as well. Do not call this method stable because the selected prefix keeps order. Equal payloads can hide order changes, so use distinct values within each group when demonstrating stability.

This method fails a no-mutation contract and any contract requiring both groups' encounter order. A balanced positive-first alternating result also cannot be represented by one contiguous partition boundary. Unbalanced sign counts need a specified leftovers policy if full alternation is requested. A sliding-window invariant about contiguous contents is a different tool.

## Alternative patterns and selection

Use [read/write compaction](read-write-pointers.md) when only a selected prefix is meaningful or a specified fill value can replace discarded items. Use stable buffered grouping when both groups must survive in order and extra storage is permitted. Use destination-slot placement for balanced sign alternation. Use numeric sorting only when numerical order is actually required.

The [contract comparison](../comparisons/partition-stability-vs-alternation.md) and [worked traces](../worked-examples/partition-boundaries-and-stable-slots.md) show why these methods are not substitutes.

## Practice problems

[Easy 905 and Medium 2149](../problem-sets/parity-partition-and-sign-alternation.md) separate arbitrary valid parity grouping from stable positive-first alternation. Their original adapters are independent of these helpers. Compile and test with `mvn -pl 04-arrays -am test`. Local testing does not claim online acceptance.

## Related patterns

[Two Pointers](two-pointers-boundaries.md), [In-place Swapping](in-place-swapping.md), [Read-Write Pointers](read-write-pointers.md) and [three-region classification](three-pointers-classification.md) each need their own movement proof. The source ledger records the stability and Java semantics references.
