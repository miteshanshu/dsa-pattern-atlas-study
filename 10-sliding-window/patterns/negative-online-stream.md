# Online first-negative windows with stable witnesses

[Chapter](../README.md) | [Repository](../../README.md)

## The input is no longer free storage

An online stream supplies one int at a time. Once a value has passed, there is no array from which to fetch it again. Keeping only the current first negative loses the next candidate when the first expires. Store every pending negative as an immutable pair of original long index and int value.

The compiled [FirstNegativeStream](../src/main/java/atlas/window/FirstNegativeStream.java) receives a positive fixed width at construction and exposes accept(value). It is single-threaded. Its deque uses the same lifetime invariant as the [array queue](negative-candidate-queue.md), but must retain values as well as positions.

## Three states, not two

During the first k -1 calls there is no complete window. accept returns Optional.empty(). Once k items exist, it returns a WindowAnswer with start and endExclusive. A complete window with no negative uses firstNegativeIndex = -1 and firstNegativeValue = 0. A matching window contains the actual negative index and value.

For width 2 and inputs 0, 4, -7, the first call is warm-up. The second call returns [0, 2), missing index -1 and value 0. The third returns [1, 3), index 2 and value -7. Returning Optional.empty for both warm-up and no-match would lose whether an answer is owed for the completed window.

## State transition and correctness

count is the number of accepted items and therefore the next original index. Before insertion, left = count - width + 1 is the new left endpoint. Expire older candidate pairs at the front, append the incoming pair only when its value is negative, then increment count. If count is still below width, return warm-up. Otherwise front is the earliest negative in [left, count), or no candidate exists.

The queue contains exactly active qualifying positions, ordered by arrival. Each emitted record copies primitive fields rather than exposing the live queue. Later accept calls cannot change an earlier answer. The record constructor validates range and witness shape, including a strictly negative value for a present witness. It cannot validate arbitrary caller-built records against unseen input or prove their earliestness. That stronger property comes from the stream algorithm.

## Index limits are part of the contract

The class uses long positions because an online source can outlive int array indexing. It rejects a call when count == Long.MAX_VALUE before any queue update. The previous accepted call may produce endExclusive == Long.MAX_VALUE. A further exclusive endpoint would not fit, so rejecting is safer than wrapping to a negative position.

The positive width is an int. Before warm-up, the smallest temporary left is 1 - width, which fits long. After warm-up left is nonnegative. Since count never exceeds Long.MAX_VALUE and subtraction happens before the final +1, the shown transition does not overflow. Tests move the private count near its limit only to exercise this guard; that is test setup, not a supported public state-editing API.

## Storage, latency and alternatives

After t arrivals, at most min(t, k) negative pairs are retained. An all-negative window reaches k pairs. Expiry removes a pair once, so processing t items costs O(t) amortized time and O(k) retained working storage. Each complete call creates one constant-sized answer; collecting all answers would add storage proportional to their count. An empty ArrayDeque can keep its allocated capacity after removals, so retainedCandidates counts live candidate pairs, not allocated bytes.

One accept may expire several items or trigger a resize. The promise is amortized processing cost, not a hard real-time latency guarantee. A ring buffer for every input value is unnecessary for this fixed predicate, because nonnegative items never need to be revisited. A rolling-sum stream has a different requirement and generally must remember outgoing values.

For revision, explain the warm-up/no-match distinction, stable record ownership, the count overflow guard and why all-negative input is the storage worst case. Compare with the [array cursor](negative-array-cursor.md). The [demo ledger](../worked-examples/first-negative-ledger.md) shows actual stream outputs, and the [practice route](../problem-sets/first-negative-practice.md) uses the same candidate reasoning in the direct problem.

## Visual explanation

![Diagram: Online first-negative windows with stable witnesses](../diagrams/negative-online-stream.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["width 2: accept 0"] --> B["count 1: warm-up, no complete window"]
 B --> C["accept 4: range 0 to 2"]
 C --> D["Complete window, no negative: index -1, value 0"]
 D --> E["accept -7: range 1 to 3"]
 E --> F["Stable answer: index 2, value -7"]
```

</details>
