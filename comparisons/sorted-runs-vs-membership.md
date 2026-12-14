# Sorted runs versus membership

## The output contract chooses the state

Remove duplicates sounds like one operation, but the phrase hides at least two decisions: which occurrences count as equal and which representatives must survive. This checkpoint uses int equality. Sorted unique-prefix output keeps one item from each sorted run. Stable arbitrary-input output keeps the first encounter of each value. Bounded sorted output keeps up to two occurrences. Unique intersection keeps a value only if both inputs contain it, once.

Those outputs are different even when a short example happens to look alike. In [4,2,4], adjacent-run filtering keeps all three values because the equal fours are separated. Stable global deduplication keeps [4,2]. Sorting then deduplicating gives [2,4], which changes the requested encounter order. A sorted-only API should reject that input before writes under the course contract rather than silently choose another task.

![Diagram: sorted runs vs membership](diagrams/sorted-runs-vs-membership.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted input; keep one per run<br/>Last retained value is sufficient<br/>Linear time; constant workspace"] -. "Different input promise" .-> B["Arbitrary input; keep first encounters<br/>Scan retained prefix for membership<br/>Quadratic worst time; constant state"]
 B -. "Another membership representation" .-> C["Arbitrary input; hash seen values<br/>Expected linear under hash model<br/>Extra membership entries"]
 C -. "Different output multiplicity" .-> D["Sorted input; keep at most two<br/>Run count or retained write minus 2<br/>Linear time; constant state"]
 D -. "Different output selection" .-> E["Unique intersection of two inputs<br/>Consume first-input membership<br/>Scan second to choose order"]
```

</details>

[Editable source](diagrams/sorted-runs-vs-membership.mmd).

## What each invariant remembers

A sorted-run frontier remembers one last retained representative. Every earlier different value is smaller, so it cannot recur after the current run without breaking sortedness. The read/write inequality protects unread originals; sortedness makes the membership summary sufficient. Both arguments are necessary. A safe write can still keep the wrong values.

An arbitrary-input prefix scan remembers the answer in caller storage and checks every new candidate against that prefix. Its membership proof is direct, and it needs no extra set. In the worst case, every distinct candidate scans a growing prefix, so the same proof that explains correctness also exposes quadratic work.

A stable hashed method remembers consumed membership in a HashSet and appends only on successful insertion. The set answers whether to keep the item; the input scan decides when and in what order to keep it. HashSet iteration is not involved. The state grows with the number of distinct values and cannot be described as constant workspace.

Keeping at most two sorted copies needs more than a yes/no seen bit. A run counter records retained multiplicity, or the retained output value at write-2 shows whether two copies of the current value are already present. That position belongs to compacted output. The original read-2 position is not a substitute once earlier writes have changed the array.

For unique intersection, available initially represents the distinct values in the first input. A successful removal during the second scan proves membership and consumes the one allowed output. It is a different invariant from seen-so-far deduplication. A failure may mean never present or already emitted; both safely prescribe no output.

## Shared frontiers do not equal shared results

For a selected range, the core methods return an absolute end index rather than a retained count. Output means [from,end), not the whole physical array. Outside positions are unchanged; the unused selected tail is unspecified. Clearing that tail would add a promise and writes the user did not request. A caller needing a compact independent array should choose the fresh-copy method and count its storage.

The 80 practice takes the official whole-array entry and returns a count, which equals an end only because its range begins at zero. The 349 practice returns a fresh exact-size array and preserves both inputs. Its official any-order result is narrowed deliberately to second-input encounter order for deterministic course tests. Do not turn those distinct interfaces into one imagined generic judge signature.

## Costs under stated assumptions

Let m be the selected length and u its distinct count. Validated sorted-run compaction takes Theta(m+1) work and constant scalar workspace. Validation is a separate whole-range pass before mutation. Stable prefix membership scanning is O(m*u+1), with quadratic worst case and constant scalar state. Stable hash membership is expected O(m+1) under the proper-dispersion/amortized hash-table model and uses O(u) membership state.

These are algorithmic bounds, not measured rankings. Oracle conditions constant HashSet basic operations on proper dispersion. No unconditional worst-case linear hash theorem is claimed. Java boxing, growth and table entries are part of the ordinary membership representation, even though no precise byte count is promised here.

A fresh stable deduplication result first copies the range, mutates that working buffer and makes an exact-size result copy. Its O(m+u) temporary/membership storage is separate from O(u) returned storage. In unique intersection, let input lengths be a and b, c=min(a,b), v distinct first-input membership and k common unique values. The hash method uses expected O(a+b+c+1) time, O(v+c) construction/membership workspace and O(k) returned storage. It does not save set memory by silently swapping inputs, which would change the documented encounter-order policy unless separately restored.

## Counterexamples worth remembering

[1,2,1] breaks a last-retained-only test on unsorted input. [4,2,4] shows that sorting can destroy desired encounter order. [1,1,1,2,2,2] shows why compacted write-2 history differs from read-2: after the first 2 is written at index 2, testing the next 2 against index 2 can wrongly reject it, while retained index 1 still contains 1 and correctly allows it.

For intersection, first [4,9,5] and second [9,4,9,8,4] require unique common membership. Deduplicating first alone would include 5. Deduplicating second alone would include 8. Testing contains without consuming or recording emissions would repeat 9 and 4. The course result [9,4] is selected by second-input order, not by a set iterator.

A marker value such as zero fails on a legal zero payload. Looking for a negative marker fails on the course full-int domain. Treating aliases as independent arrays fails if a supposedly read-only implementation sorts or writes one input. Declaring a fresh empty result without actually allocating distinct storage violates the chosen identity contract even though its printed values match.

## Recognition and practice routes

Choose [slow-fast retained-prefix compaction](../patterns/slow-fast-pointers.md) for sorted one-copy output when mutation and an unspecified tail are allowed. Choose [HashSet membership](../patterns/hash-set-membership.md) for separated repeats when expected hash costs and extra entries fit. Choose the prefix-scan baseline when constant state matters more than worst-case time on the intended input size. These are not rankings independent of constraints.

[Remove Duplicates 26](../problem-sets/remove-duplicates-from-sorted-array.md) is the existing one-copy exercise. [Remove Duplicates II 80](../problem-sets/remove-duplicates-from-sorted-array-ii.md) requires at most two copies with constant extra space. [Intersection 349](../problem-sets/intersection-of-two-arrays.md) requires a unique common result. [Contains Duplicate 217](../problem-sets/contains-duplicate.md) asks only for existence and can stop on the first repeated insertion. Each practice has a current verified identity; reusing an idea here does not mark later original source rows complete.

What evidence lets one representative replace all prior membership? Which output order is required? Does the answer preserve multiplicity? Is the result a logical prefix or an owned array? What state is sufficient, and what cost does that state add? These questions distinguish the methods more reliably than remembering that each loop has two indices.

[Source note](../04-arrays/notes/08-remove-duplicates.md) | [Arrays](../04-arrays/README.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
