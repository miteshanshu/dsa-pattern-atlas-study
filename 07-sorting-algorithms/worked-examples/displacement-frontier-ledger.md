# Follow the candidate boundary, not the heap array

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## The actual trace

Input `[6, 5, 3, 2, 8, 10, 9]`, k=3, h=4. The [demo](../src/main/java/atlas/sorting/DisplacementHeapDemo.java) prints the following states from the compiled trace. Each candidate list is a sorted snapshot before removing its minimum, not PriorityQueue iteration order.

![Diagram: displacement-frontier-ledger](../diagrams/displacement-frontier-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Candidates 2, 3, 5, 6<br/>Emit 2, admit 8"] --> B["Candidates 3, 5, 6, 8<br/>Emit 3, admit 10"]
 B --> C["Candidates 5, 6, 8, 10<br/>Emit 5, admit 9"]
 C --> D["Candidates 6, 8, 9, 10<br/>No unread values remain"]
 D --> E["Drain 6, 8, 9, 10<br/>Output 2, 3, 5, 6, 8, 9, 10"]
```

</details>

- Output 0: candidates `[2, 3, 5, 6]`, emit 2, prefix `[2]`; admit 8.
- Output 1: candidates `[3, 5, 6, 8]`, emit 3, prefix `[2, 3]`; admit 10.
- Output 2: candidates `[5, 6, 8, 10]`, emit 5, prefix `[2, 3, 5]`; admit 9.
- Output 3: candidates `[6, 8, 9, 10]`, emit 6, prefix `[2, 3, 5, 6]`; no unread input.
- Output 4: candidates `[8, 9, 10]`, emit 8, prefix `[2, 3, 5, 6, 8]`.
- Output 5: candidates `[9, 10]`, emit 9, prefix `[2, 3, 5, 6, 8, 9]`.
- Output 6: candidates `[10]`, emit 10, prefix `[2, 3, 5, 6, 8, 9, 10]`.

The original array remains unchanged by `trace` and `sortedCopy`. `sortInPlace` instead overwrites each output slot after its original value has already entered the heap. At output 0, unread begins at 4; at output 1 it begins at 5. No write reaches that unread frontier.

## Check the extreme window sizes

With k=0 and promised sorted input `[1, 2, 3]`, hold one value, emit it and admit the next. The code still scans all n values. With a huge nonnegative k, hold all n values and drain them. The width helper checks k>=n before computing k+1, so Integer.MAX_VALUE does not wrap negative.

With the false promise `[3, 2, 1]`, k=1, the first candidates are `[2, 3]`. Emit 2 and only then admit 1. The prefix is already wrong and cannot be repaired by sorting later candidates. The method returns `[2, 1, 3]`. This is a documented precondition failure, not an expected sorted result.

## The trace is not the fast algorithm's storage bound

Every snapshot copies the sorted candidate view and the full output prefix. The 48-value cap is checked before building those copies. Returned records copy lists again into immutable retained values; later operations cannot change an older step. This can take O(n·h*log(h+1)+n²) time and O(n·h+n²) retained values. Ordinary sorting does not store these snapshots.

Return to [the proof](../patterns/bounded-displacement-frontier.md), [promise checking](../patterns/displacement-promise-checking.md) and [practice](../problem-sets/nearly-sorted-practice.md). Why would showing the heap's internal array as sorted teach the wrong thing? Which input index must have been read before output 2?
