# Stable ties, explicit ties and separate stable passes

[Main note](../notes/11-sort-by-multiple-conditions.md) | [Chapter](../README.md) | [Root](../../README.md)

## Two ways to retain an earlier order

A stable sorting algorithm keeps equal-comparator rows in their current relative order. An explicit arrival index makes earlier arrival a final comparison key. These can return the same order, but they express different contracts. A stable sort does not know what happened before the current input was assembled.

![Diagram: stability-and-explicit-ties](../diagrams/stability-and-explicit-ties.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Alternative implementations<br/>Not consecutive stages"]
 space
 B["One composed stable sort<br/>Group, score, optional label"]
 space
 C["Separate stable passes<br/>Label, then score, then group"]
 space
 D["Decorated comparison<br/>Requested keys, then source index"]
```

</details>

For C=(1,90,c) followed by D=(1,90,a), an input-order comparator considers them tied and stable sorting keeps C,D. A label comparator instead returns D,C. Adding source index after label keeps source order only when the labels also tie. Adding source index before label makes the label irrelevant for distinct positions. Priority order still matters at the final key.

The [library](../src/main/java/atlas/sorting/MultiKeyOrdering.java) keeps this distinction explicit. `sorted` uses stable List.sort with the requested row comparator. `measured` adds the source index after every requested row key. Neither depends on HashMap iteration order.

## Stable passes are an alternative

To obtain group ascending, score descending, label ascending, first sort labels ascending. Then stably sort scores descending. Finally stably sort groups ascending. Each later pass rearranges groups of its own key while preserving the already established lower-priority order within ties.

After the label pass, labels are ordered everywhere. The score pass may move different scores across one another, which is intended, but within each score it preserves label order. The final group pass may move different groups, but within each group it preserves score and then label order. This induction explains least-important-first stable passes.

One composed sort, separate stable passes and explicit index decoration are different implementations. Within the stable-passes alternative alone, its own passes are sequential.

## A wrong pass order

Take A=(2,90,b), B=(1,70,z), C=(1,90,c), D=(1,90,a). Sorting groups first gives B,C,D,A. Sorting score next moves A into the score-90 block, crossing the earlier group partition. The primary condition is now broken. Making every sort stable does not rescue the wrong priority order.

## Comparison and storage costs

With k fixed-cost fields, one composed sort takes `O(k * n log n)` worst-case key work. It often stops before reading all k fields. Separate passes take k sorts, each by one field, also `O(k * n log n)` worst-case key work. This does not mean their constants or comparison schedules match. The library has two or three passes, depending on tie policy.

String keys add their character-comparison cost. A label pass may inspect O(L) UTF-16 units per comparison. The composed comparator avoids that work when numeric keys already differ. Both library methods make an O(n) reference copy and return an unmodifiable list; Java's object sorting also has O(n) workspace in the worst case. The records and strings are not deep-copied.

The insertion alternative has O(n²) comparisons and shifts in the worst case. It preserves ties by shifting only strictly larger predecessors. It is easier to trace and useful for a small oracle, but not the large-input default.

## Choose from the required output

Use the composed comparator when one operation owns all priorities. Use stable passes when independent UI actions or already ordered input make that model useful, while keeping pass priorities explicit. Add an original sequence key when earlier order must survive changes of sorting implementation or input assembly. Use a fully specified value tie key only when the output contract requires it.

[Comparison laws](lexicographic-order-contracts.md) | [Practice](../problem-sets/multiple-conditions-practice.md)


## Template implementation

This is the complete stable-passes method from the linked compiled class, not a separate class. Each pass is stable and works on the copied list. Sort the least important requested key first. The input-order policy omits the label pass.

```java
public static List<Row> stablePasses(List<Row> input, Tie tie) {
        Objects.requireNonNull(tie, "tie");
        List<Row> copy = checkedCopy(input);
        if (tie == Tie.LABEL_ASCENDING) {
            copy.sort(Comparator.comparing(Row::label,
                    Comparator.nullsLast(Comparator.naturalOrder())));
        }
        copy.sort(Comparator.comparingLong(Row::score).reversed());
        copy.sort(Comparator.comparingInt(Row::group));
        return List.copyOf(copy);
    }
```
