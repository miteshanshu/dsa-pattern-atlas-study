# In-place swapping preserves both old payloads

## Central idea

A swap exchanges two existing slots. In-place says the caller-owned storage is reused, not that old values survive automatically. If I need the old left value after overwriting left, it must first survive somewhere else. One scalar temporary is enough for an endpoint pair.

## Why it works

Let old left be x and old right be y. Saving x keeps it outside the two changing slots. Writing y into left establishes one required result, even though the old x disappears from that slot. Writing saved into right establishes the other. Only after these writes should the boundaries move. The argument depends on value lifetime, not on whether x/y happen to be different.

## Recognition clues

The output is a permutation of existing positions, the caller allows mutation, and a small saved value can break the overwrite dependency. Reversal has a known partner for each endpoint. A general reordering can need a larger cycle or a separate placement rule; the ability to exchange two slots does not decide that rule by itself.

## Preconditions

The template accepts a nonnull char array and reverses char units. Official 344 inputs are printable ASCII. Empty arrays and arbitrary char-unit payloads are explicit course extensions. The caller must permit its old order to change, and all aliases observe the writes. No auxiliary array or recursion stack is allocated by this method.

## Typical problem types

Endpoint reversal, a proved partition step and some sorting algorithms use swaps. Each has its own position-selection invariant. Equal-key stability does not follow from in-place storage: moving a distant occurrence can change its relative order with another occurrence. This lesson proves reversal, not every possible swap-based transformation.

## Template implementation

```java
  public static void reverseString(char[] letters) {
    Objects.requireNonNull(letters, "letters");
    int left = 0;
    int right = letters.length - 1;
    while (left < right) {
      char saved = letters[left];
      letters[left] = letters[right];
      letters[right] = saved;
      left++;
      right--;
    }
  }
```

This exact method comes from [ReverseStringPractice](../04-arrays/src/main/java/atlas/arrays/ReverseStringPractice.java). Keep the complete class and Objects import when running it locally. The official judge uses an instance entry, described in the separate [practice explanation](../problem-sets/reverse-string.md).

## Worked example

With endpoints twelve/four, saved first becomes twelve. The first array write leaves four/four in the slots, so saved is then the only surviving twelve among this local state. The second write gives four/twelve. Without that saved value, assigning right from the already-changed left simply writes four again.

## Step-by-step dry run

In hello, save h, write o into position zero, write h into position four. Then save e, write l into position one and e into position three. The middle l maps to itself and the guard stops. Indices identify where to write; they are not containers for the overwritten letters.

## Pattern-specific diagram

![Diagram: in place swapping](diagrams/in-place-swapping.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Endpoints 12 and 4<br/>Both original payloads are needed"] --> B["saved gets old left 12<br/>Array endpoints still 12 and 4"]
 B --> C["left gets old right 4<br/>Array endpoints now 4 and 4<br/>Old 12 survives only in saved"]
 C --> D["right gets saved 12<br/>Endpoints now 4 and 12<br/>Then advance the boundaries"]
 style D fill:#e5f2ed,stroke:#347568
```

</details>

[Editable source](diagrams/in-place-swapping.mmd).

## Complexity

Each pair uses one temporary payload and two array writes. Whole reversal performs floor(n/2) swaps with Theta(n+1) work and O(1) auxiliary space. A single swap has constant work, but the full arrangement may perform many swaps. A clone made by the caller is part of that caller's complete memory cost, even though the inner helper does not allocate.

## Common variants

A range mutator validates endpoints before exchanging selected positions. A fresh-output method avoids destructive dependencies by writing another object, but allocates result storage. Recursive reversal still needs stack space. Swapping reference-array slots would exchange references rather than deep-copy their objects; the compiled templates here use primitive payloads only.

## Common mistakes

Two assignments without saving the first overwritten value lose data. Rebinding a local parameter does not replace the caller's array. Reversing every mirror pair twice restores the old order. Advertising an entire String-to-char-array-to-String workflow as constant-space counts only the inner swaps and ignores the actual copies.

Do not replace the clear temporary with arithmetic/XOR tricks. Arithmetic and XOR shortcuts add numeric and same-slot reasoning without helping this loop. A saved scalar works for every valid payload without transforming it. The loop guard also avoids a same-position exchange at the center.

## Failure conditions

Read-only callers, callers that need the old order through an alias, or an output that is not a permutation may need another method. A two-slot swap does not by itself prove that the selected pair is correct. With insufficient saved state, later writes can destroy data needed by the output.

## Alternative patterns

Use a fresh reversed copy when original storage must stay unchanged. Use [Element Shifting](element-shifting.md) when an ordered block must move by an offset and a separate free-capacity/logical-size contract permits it. For an aggregate, [tracking](single-pass-tracking.md) may avoid rearrangement entirely.

## Practice problems

[Reverse String](../problem-sets/reverse-string.md) requires a genuine constant-workspace mutation. [Reverse Prefix of Word](../problem-sets/reverse-prefix-of-word.md) reuses the swap idea only after copying immutable String content and finding the first matching endpoint. The different whole-method space claim is part of the exercise.

## Related patterns

[Two Pointers](two-pointers-boundaries.md) chooses the mirror partners and proves progress. [In-place Modification](in-place-modification.md) gives the broader ownership contract. The earlier [space-analysis example](in-place-algorithms.md) remains a separate reviewed lesson, not automatic completion of this source row.

[Arrays](../04-arrays/README.md) | [Comparison](../comparisons/mirror-placement-vs-endpoint-elimination.md) | [Root](../README.md)
