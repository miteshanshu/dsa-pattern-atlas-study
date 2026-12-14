# Intersection order, storage and hash capacity

[Hashing](../README.md) | [Repository](../../README.md)

## Equal sets can have different array representations

A=[9,4,7,9,1] and B=[9,4,2,4] share 4 and 9. The baseline and hash-removal demo return [9,4], while sorted copies return [4,9]. All contain the same distinct values. Their arrays are not equal in positional order. A test should check both the mathematical result and whichever order the method actually promises.

![Diagram: intersection order and capacity](../diagrams/intersection-order-and-capacity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Same mathematical answer<br/>shared values 4 and 9"]
 A ~~~ B["Alternative 1: nested scans<br/>first-array order 9,4"]
 B ~~~ C["Alternative 2: hash removal<br/>scan order 9,4 here"]
 C ~~~ D["Alternative 3: sorted copies<br/>increasing order 4,9"]
 D ~~~ E["Separate alternatives<br/>not consecutive algorithm stages"]
```

</details>

[Editable source](../diagrams/intersection-order-and-capacity.mmd).

## Compare the actual operations

| Method | Selection rule | Output order | Time | Storage beyond inputs |
| --- | --- | --- | --- | --- |
| Nested scans | linear membership and prior-output search | first input's first occurrences | O(nm+nk+n) | O(k) output and conversion |
| Hash removal | store shorter, scan longer, emit on removal | scanned input's first occurrences | expected O(n+m) | O(min(n, m)) lookup plus O(k) output |
| Sorted copies | advance smaller position, skip equal runs | increasing values | O(n log n+m log m+n+m) | O(n+m) copies plus output and sort workspace |

Here k is unique output size. Hash time assumes suitable dispersion. None of these methods mutates either input array. They return detached primitive arrays. Empty inputs produce empty output; null arrays are rejected. Equal-size inputs in the hash method store the first and scan the second, a deliberate tie rule.

## Why smaller-side hashing helps

The lookup need only tell whether a scanned value belonged to the other side. Storing the shorter array bounds its number of inserted keys by min(n, m). Repeats can reduce that count further. Building both sets is valid, but not required for this output. Counting only the intersection avoids the output list, though it still needs a uniqueness rule such as successful removal.

The array scan visits n+m input elements in total, ignoring possible early termination. It does not iterate the depleted HashSet. That matters because HashSet's iterator cost includes size plus backing capacity. Removing almost every value does not promise that its backing table shrinks. A caller-owned set with current size 1 can still have a large table.

For two already-built sets, iterating the smaller current size is a useful starting choice, not a universal guarantee about table capacity. If they were freshly built without large preallocation or deletion, capacity is proportional to inserted size. The suffix buckets in [2306](../solutions/naming-company-2306.md) satisfy that controlled construction pattern.

## Sorted input changes the tradeoff

Two pointers can intersect sorted arrays in linear scan time and constant pointer state, excluding output. The equal-run skip makes the result unique. That claim does not include sorting unsorted arrays. The tested implementation clones first to preserve ownership, so its additional copies cost O(n+m). Comparing values with subtraction can overflow on integer extremes; relational comparisons avoid that bug.

Sorting also removes scan-order representation. If a caller asks for first-occurrence order or original indices, sorting requires extra information or a different method. HashSet iteration alone also cannot satisfy those order requirements. This is why the [main API](../notes/15-find-common-elements.md) names each method and explains its order rather than calling every result simply ordered.

## Practical mistakes and revision

Do not benchmark a JDK 7 forum example and report it as a Java 17 fact. Do not call a mutable HashSet view a detached result. Do not claim O(1) total space when returning k values or cloning both inputs. Do not assume unmodifiable wrappers remove aliasing with mutable backing collections.

Use [349](../solutions/intersection-349.md) to test unique membership with any accepted order. Use [the ledger](../worked-examples/common-membership-ledger.md) to predict exact scan order. Ask which costs change when inputs are already sorted, when an input is a sparse oversized set, when only a count is needed, and when multiplicity must be preserved. Compare [set and multiset contracts](set-and-multiset-intersection.md).
