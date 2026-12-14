# First-negative ledger: follow identity through expiry

[Chapter](../README.md) | [Repository](../../README.md)

## Use positions and values in separate columns

The compiled demo uses [4, -2, -9, 0, 5, -3, 7] and width 3. The queue below stores original positions. Values are shown separately so repeated values would not disguise which occurrence expires. The left boundary is right -2. Negative left boundaries belong to warm-up, not output windows.

| Arrival | Left | Queue | Answer |
| --- | --- | --- | --- |
| 0, value 4 | -2 | empty | warm-up |
| 1, value -2 | -1 | [1] | warm-up |
| 2, value -9 | 0 | [1, 2] | 1 |
| 3, value 0 | 1 | [1, 2] | 1 |
| 4, value 5 | 2 | [2] | 2 |
| 5, value -3 | 3 | [5] | 5 |
| 6, value 7 | 4 | [5] | 5 |

At right 3, index 1 is exactly left and must remain. At right 4, index 1 is smaller than left and expires. At right 5, index 2 expires, but the newly arriving index 5 enters before output. There is no missing result between them because that new item belongs to the new window. The five first values are [-2, -2, -9, -3, -3].

## Why the second candidate matters

At right 2 the queue holds indices 1 and 2, values -2 and -9. The answer is 1. If I retain only the current answer, index 2 is unavailable when 1 expires. If I retain only the smaller value, I incorrectly output -9 for the first window. The queue keeps both because positional order and expiry, not numeric priority, decide usefulness.

For duplicate values [-2, -2, 0], width 2, outputs have indices 0 and 1 even though both values are -2. Deleting by value can accidentally delete the wrong occurrence. Original indices let expiry remove exactly what left. In the chosen one-step scan, at most one previously active position becomes newly stale per arrival, but the while rule is the general invariant and remains clear if the traversal is later grouped. No grouped-input behavior is added to the API.

## Trace a complete no-match

For [0, 4, 8, -1], width 2, the first two complete windows contain no negatives. Their position outputs are [-1, -1], and values [0, 0]. The final window [8, -1] has original negative index 3 and value -1. Position -1 and value -1 have different meanings; naming the field matters.

No-match arrays still have one answer per complete window. Empty input or width greater than length has zero complete windows and therefore an empty array. This distinction catches code that returns an empty output just because the candidate queue is empty.

## Counterexamples for the wrong update

Expire front <= left on [-5, 2], width 2, and the only valid negative disappears before the first output. Insert with push on [-2, -9], width 2, and the later -9 moves ahead of -2. Emit before inserting on [4, -7], width 2, and the first complete answer misses the new negative. Do not fix these with special-case outputs. Fix which window the retained state represents.

The [core](../src/main/java/atlas/window/FirstNegativeWindow.java), [stream](../src/main/java/atlas/window/FirstNegativeStream.java) and [template](../native/first-negative-template/FirstMatch.java) share this timing. The [tests](../src/test/java/atlas/window/FirstNegativeWindowTest.java) compare indices as well as values, including signed-int endpoints, random arrays and immutable stream answers. The direct baseline uses explicit scans rather than a second copy of the queue recurrence.

## Complexity from the trace

This run examines 7 incoming items, appends 3 negative positions, removes 2 expired positions and emits 5 answers. Those numbers are instance-specific, not a promise of exactly 2 n updates. In general each negative enters once and leaves at most once. The queue working set never exceeds width. The output remains separate storage even when every value is zero.

For revision, reconstruct the queue before reading each row above. Explain why index 2 is retained while it is not the answer. Then use the [practice route](../problem-sets/first-negative-practice.md) to compare first position, value rank and maximum. Same window geometry does not imply the same retained state.

## Visual explanation

![Diagram: First-negative ledger: follow identity through expiry](../diagrams/first-negative-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["right 2: queue positions 1, 2"] --> B["Window 0 to 2 answers position 1"]
 B --> C["right 3: left 1 keeps position 1"]
 C --> D["right 4: left 2 expires position 1"]
 D --> E["Queue front 2 now answers -9"]
 E --> F["right 5: expire 2, append 5, answer -3"]
```

</details>
