# Choosing a String Rotation Check

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## The reduction and the matcher are separate decisions

All three implementations in [StringRotations](../05-strings/src/main/java/atlas/strings/StringRotations.java) check the same equal-length cyclic-order relation. They differ in how candidate windows are represented and how repeated comparisons are avoided. A short expression is not automatically a fast algorithm, and an allocation-free text view is not automatically a constant-space algorithm.

![Diagram: string rotation search choice](../05-strings/diagrams/string-rotation-search-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Equal length cyclic order"] --> B{"Need linear work?"}
 B -->|No| C["Offset scan"]
 B -->|Yes| D{"Avoid text copy?"}
 D -->|No| E["Doubled text and KMP"]
 D -->|Yes| F["Virtual text and KMP"]
```

</details>

## Work and retained information

| Method | Worst-case work | Auxiliary space | Main tradeoff |
| --- | --- | --- | --- |
| Every offset, direct comparison | O(n squared) | O(1) | Simple proof, repeated prefix work |
| Concrete doubled text plus KMP | O(n) | O(n) | Clear reduction, extra text allocation |
| Virtual doubled text plus KMP | O(n) | O(n) | No doubled text copy, careful bounds |

These bounds use UTF-16 code units and fixed-width index arithmetic. The KMP prefix table has n entries. Virtual scanning avoids a second text allocation but retains this table. The concrete version checks doubled int length arithmetic before allocating; enough heap remains a separate requirement. The library does not advertise a maximum allocatable String size from one machine.

For small official Rotate String inputs, all three methods are practical. The direct baseline is valuable because each comparison can be explained without a preprocessing table. For larger repetitive strings, the exact linear matcher avoids restarting long prefix comparisons at nearby starts. The representation proof stays the same in either case.

## Why frequencies and sorting do not work

Rotation preserves the multiset of units, so unequal counts disprove a rotation. Equal counts do not prove one. abcde and abced have identical counts but different cyclic order. Sorting both strings would deliberately discard the information the question asks to preserve.

A frequency precheck can be added as an early rejection, but it is not necessary for the exact matcher and does not improve its O(n) worst-case bound. Adding it would introduce another representation and another proof obligation without changing the main algorithm. The current implementation keeps the exact ordered comparison direct.

Reversal is different too. abc becomes cba under reversal, while its rotations are abc, bca and cab. A task allowing both orientation reversal and rotation needs that larger operation set stated explicitly. Do not silently broaden the contract because both transformations move characters.

## A platform contains call is an interface, not a complexity proof

An expression using source+source and contains can express the mathematical reduction neatly. Java's String API defines exact sequence containment. It does not promise this implementation's KMP worst-case bound. A claim about asymptotic search work therefore needs a chosen matcher or a carefully versioned implementation analysis.

The concrete teaching method calls this repository's tested KMP implementation. The virtual method uses the same prefix-function definition and performs its own text scan. Both make their linear claim inspectable. They do not rely on a rolling hash or accept a hash equality as proof.

A hash-based variant would need a collision policy. Exact verification after a hash match protects correctness, but adversarial collisions can change the worst-case work. That is a separate tradeoff, not an interchangeable explanation for these deterministic methods.

## Rotation versus repeated substring

Ordinary rotation compares two strings and accepts offset zero. Repeated Substring Pattern compares one string against itself at a nontrivial offset. Searching s inside s+s without excluding the original copies returns true for every nonempty s, including a and aba. That is not a solution to repetition.

The compiled repeatedBlock method searches only complete windows beginning from one through n-1. A nontrivial self-rotation implies periodic copies through the gcd argument in the [pattern guide](../patterns/rotation-concatenation-search.md). The shortest observed shift is not needed, and one successful shift need not equal the smallest block length.

An alternative repetition algorithm computes the longest border of s. If its length is b, the candidate period is n-b; a repeated block requires b>0 and n divisible by n-b. That is another valid route, but it has its own period proof. This batch teaches the doubled-window reduction because it is the technique mapped to the source row. The border formula is not silently substituted for that required explanation.

## Choosing the unit comes first

Official lowercase English tasks have one code unit per letter. The educational library accepts general Java String values and states code-unit semantics. A surrogate pair can be split by a code-unit shift. Tests include that behavior so it cannot be mistaken for a grapheme-aware method.

If a product requirement means user-perceived characters, segment into the appropriate units first and define equality there. Normalization and case folding may also change length. Applying the current equal-length check before resolving that representation could answer the wrong question. Those extensions are outside this bounded algorithm contract.

Use the [window trace](../worked-examples/string-rotation-windows.md) to check endpoints and the [practice](../problem-sets/string-rotation-practice.md) to distinguish the two official tasks. Later source rows are not completed by mentioning related string transformations here.
