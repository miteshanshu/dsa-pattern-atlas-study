# Restore validity, retire starts, or keep a prefix frontier

[Chapter](../README.md) | [Repository](../../README.md)

A repeated while loop is not one interchangeable proof. State what deletion means before choosing a container.

### Longest nonnegative sum at most a budget

Excess cannot recover by future extension. Record after restoring validity. The live state is feasible, possibly empty.

### Count nonnegative sum at most a budget

Use the same frontier. Every retained suffix is valid. Add the settled width. The live state is feasible, possibly empty.

### Shortest nonnegative sum at least a positive target

A removed start has already reached its earliest sufficient end. Record before each removal. The live state after shrinking is insufficient.

### Shortest signed sum at least a target

A prefix start is fulfilled or dominated. Record at fulfilled front removals. The live state is an increasing prefix frontier, not one cost window.

## Two signed counterexamples

With [4,-2,1] and upper budget 3, a plain restoration loop removes 4 immediately. Yet the entire original array later sums 3 and is the longest feasible interval. Future extension can repair old excess, so the discarded start was not safe.

With [1,-1,3] and lower target 3, the plain shortest loop records length 3, removes 1, then sees sum 2 and stops. Removing the next negative would expose [3] of length 1. The invalid live state does not imply every suffix is invalid. This is a different failure from the first example.

No change from greater-than to greater-or-equal repairs a broken order property. Signed arrays can still have linear algorithms, but their retained candidates need different information.

## The prefix deque for 862

Let prefix[e] be the sum before boundary e. Interval [s,e) is sufficient exactly when prefix[e]-prefix[s]>=k. A later candidate start b dominates an earlier a when prefix[b]<=prefix[a]. For every future end, b gives at least as much interval sum and a strictly shorter interval. Delete a from the back. Keeping only nondominated starts makes their prefix sums strictly increasing.

When the oldest candidate s at the front becomes sufficient, record e-s and remove it. Any future end gives a longer interval for this start, so it cannot beat what was just recorded. Since prefix sums increase along the deque, if the front is insufficient, all later candidates are also insufficient for this end. Repeat front removals while sufficient, then remove dominated backs and append the current boundary.

Front deletion finishes a start; back deletion proves it unnecessary even before it is sufficient. These are different arguments. Insert the current boundary after queries so the empty interval is not an answer. The [complete native solution](../solutions/variable-signed-shortest-862.md) uses long prefixes and O(n) storage.

## Other important boundaries

An exact-sum predicate is neither a longest upper-budget predicate nor a shortest lower-target predicate. A minimum cover may tolerate extra characters, while fixed anagram equality cannot. An at-most zero budget counts zeros, not the numeric sum of a binary array. Sorting changes original contiguity. A deque for a maximum answers value dominance, not prefix-sum dominance.

The earlier [when-valid guide](../../patterns/monotone-valid-window.md) and [minimum-cover guide](../../patterns/minimum-cover-deficit-window.md) retain their separate contracts and code. This row adds recognition and comparison, not automatic completion of later occurrences. Choose the alternative from the exact objective and input domain, not from a keyword.

## Visual explanation

![Diagram: Restore validity, retire starts, or keep a prefix frontier](../diagrams/variable-window-direction-and-signed.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the reason for deleting a start"] --> B["Upper-budget scan: excess persists under extension"]
 B --> C["Its settled live interval is feasible"]
 C --> D["Different lower-target scan: earliest sufficient end recorded"]
 D --> E["Its settled live interval is insufficient"]
 E --> F["Signed-prefix alternative: fulfilled fronts, dominated backs"]
 F --> G["Its deque is a prefix frontier, not one live interval"]
```

</details>

[Editable diagram source](../diagrams/variable-window-direction-and-signed.mmd).
