# Forward first-match cursor over a retained array

[Chapter](../README.md) | [Repository](../../README.md)

## What changes when the whole array is available

The queue retains every active negative because it may need the next one later. With a retained random-access array, I can rediscover that next negative by scanning forward when necessary. The scan must never restart at each window's left endpoint. A single cursor carries the already ruled-out prefix across windows.

The preconditions are static item qualification, forward-moving fixed windows and access to the original array. The predicate remains value < 0. Changing old values during the run invalidates the reasoning. A one-pass stream without retained values cannot use this same storage argument.

## Cursor meaning

Before processing window [left, end), advance candidate to at least left so it cannot refer to expired data. Then advance while candidate < end and its value is nonnegative. Stop at the first negative or at end. If candidate < end, emit its index; otherwise emit -1.

The complete compiled method is cursorIndices in [FirstNegativeWindow](../src/main/java/atlas/window/FirstNegativeWindow.java). In compact form, its important update is candidate = max(candidate, left), followed by a guarded forward scan. The scan checks its bound before reading the array.

The invariant is that every position inside the current window and before candidate is known not to answer. An expired old candidate is skipped by max. Nonnegative scanned values remain nonnegative for future windows. A negative candidate stays at the cursor until it expires, so repeated windows can reuse it without rescanning.

## Follow a no-match region

For [0, 0, 0, -4, 0] and k = 2, window [0, 2) scans 0 and 1, then stops at end 2 and emits -1. The next window [1, 3) starts with candidate 2 rather than rescanning 1. It checks 2, reaches end 3 and emits -1. Window [2, 4) checks 3 and finds -4. The next window keeps index 3 because it is still inside. Results are [-1, -1, 3, 3].

A cursor may equal an old exclusive end. That is not an invalid state. It means the current inspected region had no match, and the next incoming position is the first uninspected candidate. Do not increment it past the old end without examining the newly available item.

## Why it is linear, despite the nested loop

The outer loop runs n - k + 1 times. candidate starts at 0 and never decreases or passes n. Its increments therefore total at most n. The sum of all inner-loop work is O(n), not O(nk). Each window also does constant work, so total time is O(n). The returned array costs O(n - k + 1); candidate and loop bounds use O(1) working storage.

By contrast, scannedIndices resets a local position to every new left boundary. It can revisit the same nonnegative run k times. The two algorithms look similar but have different state carried between windows. All-nonnegative arrays are a useful adversarial test for this difference.

## Limits and comparisons

The cursor does not keep a live queue of all eligible positions. If the query changed to counting all negatives or selecting the second negative, this single answer cursor would not be enough by itself. It also does not directly support moving left backwards. Online input needs the [candidate stream](negative-online-stream.md), because a future successor value cannot be fetched from an array that does not exist.

No arithmetic is performed on values, so all int values are safe. width > n returns an empty output before calculating n - width + 1. For fitting widths, left + width never exceeds n, so the exclusive-end calculation fits an int. Null and invalid widths follow the main core contract.

For practice, derive the no-match trace above by hand, then compare the cursor with the queue on [4, -2, -9, 0, 5, -3, 7]. They must return the same original indices even though their retained state differs. The [practice route](../problem-sets/first-negative-practice.md) supplies official first-negative examples. The cursor is an alternative for this row, not a replacement for understanding Queue / Deque.

## Visual explanation

![Diagram: Forward first-match cursor over a retained array](../diagrams/negative-array-cursor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Window 0 to 1: 0, 0"] --> B["cursor reaches exclusive end 2: missing"]
 B --> C["Window 1 to 2: inspect only new index 2"]
 C --> D["cursor reaches end 3: missing"]
 D --> E["Window 2 to 3: index 3 has -4"]
 E --> F["Keep cursor 3 while it stays active"]
```

</details>
