# Uniqueness Tracking

[HashSet note](../08-hashing/notes/02-hashset-basics.md) | [Membership checking](set-membership-checking.md) | [Repository](../README.md)

## Recognize a state transition, not merely a container

This pattern fits a stream where each equality class should trigger work only on its first arrival. The output might be distinct values, a duplicate flag or a count of distinct values. The question is whether the current value was absent before this step. A set's add result answers that directly.

I first decide what equal means. Case-sensitive strings treat Aa and aa as different. If a problem defines normalized equality, normalization must be explicit and applied consistently to every input and lookup. Do not silently lowercase data just because it seems convenient. Stable equals and hashCode are required for stored objects.

![Diagram: set-uniqueness-tracking](../08-hashing/diagrams/set-uniqueness-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Read the next arrival<br/>Seen holds the earlier prefix"]
 space
 B["Try add; choose one case<br/>The cases below are alternatives"]
 space
 C["True: emit this occurrence<br/>No earlier equal value exists"]
 space
 D["False: do not emit again<br/>An equal value is already seen"]
 space
 E["Continue in input order<br/>The prefix invariant grows"]
```

</details>

## Keep the invariant attached to the processed prefix

Before processing position i, seen contains exactly the equality classes in input positions before i. Start with an empty set. When add(input[i]) returns true, the value has no earlier equal representative, so emit it. When it returns false, the value already belongs to that processed prefix and must not be emitted again. In either case the invariant now covers the prefix through i.

This proves both directions of deduplication. Every emitted value is a first occurrence, and every equality class is emitted when its first occurrence arrives. Encounter order follows the loop's left-to-right traversal and append operation, not the set's internal order. A final traversal of an unordered set would not establish the same output contract.

## Template implementation

```java
    public static <E> List<E> firstOccurrences(List<? extends E> input) {
        Objects.requireNonNull(input, "input");
        ChainedSet<E> seen = new ChainedSet<>();
        List<E> result = new ArrayList<>();
        for (E value : input) if (seen.add(value)) result.add(value);
        return frozen(result);
    }
```

This exact method belongs to the compiled SetMembership class. Its ChainedSet dependency and frozen helper are defined in the [main note](../08-hashing/notes/02-hashset-basics.md). The template accepts null as a possible value and returns a detached unmodifiable list structure. Element objects are not deep copied.

## Dry run and the baseline it improves

For BB, Aa, BB, C, seen starts empty. BB changes it, so append BB. Aa changes it, so append Aa. The second BB does not change it and produces no output. C changes it and is appended. The result is BB, Aa, C, even though Aa and BB share a hash and may occupy the same bucket in the opposite chain order.

The straightforward baseline compares each arrival with the output collected so far. It is correct and needs no hashing, but n distinct arrivals can cause quadratic equality comparisons. The hash-backed version uses expected amortized O(n) ordinary table work under dispersion and bounded hash/equality assumptions, plus output storage for d distinct values and table storage O(C+d). It can degrade with collisions; a growth insertion is not constant worst-case latency.

## Variants and failure conditions

To report whether any duplicate exists, stop at the first false add. To report each duplicated value once, keep a separate output-membership set or an equivalent state, because a third arrival should not repeat the duplicate report. To count occurrences, a Boolean set is insufficient. A count map is a different state model.

For window uniqueness, deleting an outgoing value from a plain set is wrong when another equal value remains inside the window. Counts or another proof are needed. For a stable sorted result, sort a separate result or choose an ordered structure and account for its costs. The first-arrival template does not sort.

This method is not atomic across threads, not bounded-memory for an unbounded stream and not a guarantee that externally repeated side effects execute exactly once across crashes. Its claim is about one sequential in-memory traversal. If identity matters rather than equality, a normal equality-based HashSet is the wrong contract.

The [verified practice route](../08-hashing/problem-sets/hashset-basics-practice.md) separates set design, repeated-start elimination and the constant-space limit that rejects a set baseline. Before selecting this pattern, name the equality relation, the lifetime of seen and the output ordering requirement.
