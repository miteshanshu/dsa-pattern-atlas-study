# Seen values and reported duplicates

[Main note](../notes/04-find-duplicates.md) | [Hashing chapter](../README.md) | [Repository](../../README.md)

A membership set answers whether a value has appeared. A duplicate-output set answers whether I have already reported that repeated value. Those are separate facts. I use two sets when the input may contain three or more copies and every repeated value must appear once in the output.

Recognition clues are "repeated values", "return each once" and an input where sorting would destroy useful arrival order. The precondition is a stable equality rule. This pattern uses exact integer equality; similar strings, nearby numbers or mutable object keys need their own rules.

Before an arrival, seen represents the processed prefix and reported represents its values that have appeared at least twice. A seen miss changes only seen. A seen hit with a reported miss appends once. A hit in both sets changes no output. This proves that the answer is complete, unique and in second-arrival order.

![Diagram: Three states distinguish new repeated and already reported values](../diagrams/duplicate-seen-and-reported.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First 3<br/>seen miss; remember 3"] --> B["Second 3<br/>seen hit; report 3 once"]
 B --> C["Third 3<br/>seen hit; already reported"]
 C --> D["Output remains 3<br/>Not 3,3 and not three pairs"]
```

</details>

The template is the [distinctRepeatedBySets method](../src/main/java/atlas/hashing/FindDuplicates.java). It performs seen.add first, then reported.add only on a seen hit. The short-circuit && is useful: a new value should not become reported at its first arrival. A list stores output order instead of depending on hash iteration.

On [4, 9, 9, 4, 9], the two first arrivals populate seen. The next 9 appends 9. The next 4 appends 4. The last 9 does not append. The answer is [9, 4], while first-arrival ordering would have been [4, 9]. This is why the result contract belongs before the data structure choice.

Expected time is O(n) under normal hashing. State is O(d+r), with d distinct values and r repeated distinct values. For existence alone, remove reported and the list, and return on the first seen hit. For counts, replace the state with a frequency map. For a sorted output, sort the final r-element answer in O(r log r) time and name that changed order.

This pattern fails unchanged when values expire. After [3, 3] leaves a moving window, reported cannot remain a permanent answer to active-window multiplicity. It also fails for pair counting: three copies have three equal pairs but still one repeated value. Use counts and a separately defined pair formula there.

Practice 217 checks existence; 442 adds a bounded-domain constant-space requirement. The latter is an example where this pattern explains the baseline but cannot satisfy the final auxiliary-space constraint. Related: [frequency transitions](duplicate-frequency-transitions.md), [comparison](../comparisons/duplicate-sets-counts-and-domain-marking.md), [practice](../problem-sets/find-duplicates-practice.md).

## Template implementation

This method is copied directly from the runnable library,with its imports and class in the linked source.

```java
    public static List<Integer> distinctRepeatedBySets(int[] values) {
        Objects.requireNonNull(values, "values");
        Set<Integer> seen = new HashSet<>();
        Set<Integer> reported = new HashSet<>();
        List<Integer> answer = new ArrayList<>();
        for (int value : values) {
            if (!seen.add(value) && reported.add(value)) answer.add(value);
        }
        return List.copyOf(answer);
    }
```
