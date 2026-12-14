# First occurrence order and global frequency

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Two independent questions

Frequency decides whether a value is eligible. Position decides which eligible occurrence wins. An implementation can get one question right and still return a wrong answer. The input `zaab` makes this visible. Both z and b have final count one. Alphabet order chooses b. Original order chooses z at index zero.

The same distinction appears with maps. An ordinary map can count correctly while iterating keys in an order unrelated to the input. A map that explicitly promises first-insertion order can support selection by entries. The two-pass pattern does not need that extra promise, because it scans original positions directly.

![Diagram: Alphabet order can disagree with original occurrence order](../05-strings/diagrams/unique-order-vs-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Input z a a b] --> B[Global counts z1 a2 b1]
 B --> C[Alphabet order chooses b]
 B --> D[Input order chooses z at zero]
 C --> E[Wrong objective]
 D --> F[Correct earliest original offset]
```

</details>

[Editable source](../05-strings/diagrams/unique-order-vs-frequency.mmd).

## Direct rescanning versus stored counts

Direct rescanning tests each position against the whole input. Its proof is simple and it needs no alphabet table, but it repeats equality checks. The provided UTF-16 baseline uses O(n^2) worst-case time and O(1) auxiliary storage. It is useful as a small-input independent reference.

Counting then scanning performs the same logical eligibility test using stored final counts. A 26-slot lowercase table gives Theta(n) time and O(1) space. A sparse map gives expected linear time under ordinary hashing assumptions and O(d) entries. In either case, the second scan keeps original order and does not sort.

Sorting is suitable when grouped values or value order are the goal. Here sorting loses the original occurrence positions unless those positions travel with the values. Restoring earliest-position selection adds bookkeeping that a direct second scan avoids. Do not call a sorted singleton the first original singleton.

## Units versus decoded values

Java charAt returns a UTF-16 unit. A supplementary value spans two such units. Two different supplementary values can share the same high surrogate, so unit frequency is not decoded-value frequency. In the string formed by U+1F600, U+1F601 and U+1F600, the shared high surrogate occurs three times. The low surrogate of the middle value occurs once at unit index 3. Under decoded equality the middle value is unique and begins at UTF-16 offset 2.

Both answers are internally correct for different questions. Neither is a grapheme-cluster ordinal. The [library](../05-strings/src/main/java/atlas/strings/FirstUnique.java) names unitIndex and codePointOffset separately. Its tests decode surrogate pairs independently and compare every returned offset against original positions.

## Offline input versus streaming input

A complete immutable String can be scanned twice. A stream might not be replayable. If the caller wants the current first singleton after every arrival, a queue and counts can track provisional candidates. That requires storage for retained candidates and a proof that stale front entries are removed. It is not an O(1)-space replacement merely because the offline lowercase count array has 26 slots.

If only the final answer matters and the alphabet is fixed, first offsets can be stored beside final counts, then the smallest offset among singleton values can be selected. That is another valid shape, but it is different from scanning table indices and returning the smallest letter. The output comparison must be by original offset.

## How I choose

Use the exact Frequency Counting + Second Pass mapping for an offline first-singleton question. Use an array only when the alphabet is guaranteed or validated. Use a map for a sparse or larger domain while preserving the same second-pass order. Choose a decoded traversal only when that equality contract is intended. Keep global frequency separate from moving-window frequency.

The [pattern guide](../patterns/frequency-counting-second-pass.md), [trace](../worked-examples/first-unique-trace.md) and [practice](../problem-sets/first-unique-character.md) keep these decisions tied to runnable code instead of treating every use of a table as the same problem.
