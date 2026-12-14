# Reverse traversal with a retained suffix

## Central idea

Process positions from right to left when the next answer needs information about the original suffix after that position. Keep exactly the suffix summary that answers the question.

## Why it works

For greatest-on-the-right output, the summary before position i is the maximum of original positions after i. It already answers the current question. After emitting it, include the original current value so the summary is ready for i-1. This is reuse of overlapping suffix work, not array reversal.

## Recognition clues

An output depends on values to its right, adjacent suffixes overlap, and the required property admits a small summary. The direction is especially useful when a left-to-right baseline repeatedly rescans the same suffix. The words right side are a clue to inspect dependencies, not proof that one scalar always suffices.

## Preconditions

This template operates on an int array with constant-cost indexed access under the stated DSA model. It deliberately mutates the caller's object and assumes no concurrent external mutation. Empty input is accepted; null is rejected. Every nonfinal suffix is nonempty, so its maximum can be seeded from an actual original value. The final output sentinel is separate.

## Typical problem types

Strict-right extrema, suffix summaries and backward dependency processing. A request for every suffix element or a detailed frequency distribution needs more state than one maximum. A request to reverse an array is a different transformation.

## Template implementation

```java
  public static int[] replaceRightInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) return values;
    int rightMaximum = values[values.length - 1];
    values[values.length - 1] = -1;
    for (int i = values.length - 2; i >= 0; i--) {
      int original = values[i];
      values[i] = rightMaximum;
      rightMaximum = Math.max(rightMaximum, original);
    }
    return values;
  }
```

This is an actual method from [ArrayTraversalPatterns](../04-arrays/src/main/java/atlas/arrays/ArrayTraversalPatterns.java), including its null check. Keep the owning class and Objects import. Run `mvn -pl 04-arrays -am test`. The same class supplies a fresh-output alternative for a caller that must preserve input.

## Worked example

For `[2,9,1]`, the last result is minus one, and the original last value seeds the suffix maximum at one. At position one, output one and retain the original nine in the summary. At position zero, output nine. The result is `[9,1,-1]`.

## Step-by-step dry run

The order at position one is save nine, write one, then extend the maximum with saved nine. Reading the newly written component instead would retain one and lose the value needed by the next output. Aliases observe the writes because there is only one array object.

## Pattern-specific diagram

![Diagram: reverse traversal](diagrams/reverse-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 2, 9, 1<br/>Seed from original 1<br/>Last output becomes -1"] --> B["i = 1: save original value 9"]
 B --> C["Write suffix maximum 1<br/>Array now: 2, 1, -1"]
 C --> D["Correct update uses saved 9<br/>rightMaximum becomes 9"]
 D --> E["i = 0 receives 9<br/>Correct result: 9, 1, -1"]
 E -->|"Contrast an invalid update"| F["Reading overwritten 1 would lose original 9<br/>Next output would wrongly be 1"]
```

</details>

[Editable source](diagrams/reverse-traversal.mmd). The contrasting invalid update identifies a lost dependency. It is not part of the correct execution.

## Complexity

For nonempty input, initialization and at most n-1 constant-work iterations give Theta(n) time. Empty input takes constant work. The template uses O(1) auxiliary state and returns the original array, so there are no newly allocated output slots. Its fresh-output alternative has the same linear time but returns n new slots in addition to constant working state.

## Common variants

Preserve input with a fresh result, or deliberately replace components in place. A reverse search can find the last qualifying position first. That is not the right early-stop rule when the requested answer is the leftmost qualifying position.

## Common mistakes

Updating the maximum before writing includes the current value in its own strict-right answer. Updating from an overwritten component loses an original value. Starting at length reads an invalid position. Using minus one as a lower bound breaks generalized negative inputs such as `[-5,-7]`.

## Failure conditions

The summary must retain all information needed later. A single maximum cannot recover the second maximum with multiplicity rules, all suffix values or their original positions. Those need different state and proofs. Likewise, a linked structure without cheap reverse access may not support this indexed template efficiently.

## Alternative patterns

The direct baseline rescans each strict suffix and is correct but quadratic. Direction alone is not a universal optimization: for a leftmost pivot, an upfront total and a forward candidate scan fit the stopping rule more directly. Compare [forward and reverse dependencies](../comparisons/forward-vs-reverse-traversal.md).

## Practice problems

[Replace Elements with Greatest Element on Right Side](../problem-sets/replace-elements-with-greatest-element-on-right-side.md), official 1299, Easy, uses suffix reuse and a saved original value. It includes increasing hints, a direct mutating baseline, the optimized mutating method and a separately read-only alternative.

## Related patterns

[Linear traversal](linear-traversal.md) explains prefix state and the separate two-pass pivot context. [Method contracts](method-contracts.md) explains caller-visible mutation.

[Arrays](../04-arrays/README.md) | [Repository root](../README.md)
