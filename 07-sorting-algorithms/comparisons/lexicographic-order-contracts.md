# A comparator is an order, not a set of preferences

[Main note](../notes/11-sort-by-multiple-conditions.md) | [Chapter](../README.md) | [Root](../../README.md)

## Read only the next undecided key

For group ascending and score descending, rows in different groups are decided immediately. Only equal groups reach score comparison. Adding a label key refines equal numeric rows but never moves a row across a different group or score.

![Diagram: lexicographic-order-contracts](../diagrams/lexicographic-order-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A group 1, score 70<br/>B group 2, score 90"] --> B["Group decides A before B<br/>Do not add score comparison"]
 B --> C["For tied groups only<br/>Higher score comes first"]
 C --> D["Zero from every requested key<br/>Same sorting class, not duplicate data"]
```

</details>

A lawful comparator has opposite signs when arguments are swapped. It is transitive. If a and b compare as zero, each must have the same comparison sign against any third row. Java requires these properties even when the comparator is not consistent with the records' `equals` method.

## A direct sign argument

Suppose a is before b and b before c. Find the earliest key at which any of those relevant rows differ. Earlier keys tie. At the first deciding key, the individual key order rules out c being before a. If all keys tie, the comparator returns zero throughout. This is why composing fixed lawful keys works, while mixing independent answers with arithmetic does not.

For primary group comparison p and secondary score comparison q, `p + q` is wrong. Primary p=1 and secondary q=-1 produce zero even though the primary condition says a must follow b. A comparator should return p when p is nonzero. It should consult q only otherwise.

## Signed extremes expose subtraction

For x=`Integer.MIN_VALUE` and y=`Integer.MAX_VALUE`, x-y overflows to a positive int. That claims x follows y in ascending order. Reversing arguments produces another overflow-prone calculation. Use `Integer.compare(x,y)` or `Long.compare` for long fields. Do not negate arbitrary values to reverse order: negating MIN_VALUE stays MIN_VALUE.

```java
Comparator<MultiKeyOrdering.Row> order =
        Comparator.comparingInt(MultiKeyOrdering.Row::group)
                .thenComparing(Comparator.comparingLong(
                        MultiKeyOrdering.Row::score).reversed());
```

This is a fragment using the [compiled class](../src/main/java/atlas/sorting/MultiKeyOrdering.java), not a separate whole class. Reversing `order` would reverse group and score together. Build the direction of each key before composing the next one.

## Null rows and null keys are different decisions

The library rejects a null row before sorting, even for a singleton list. A null label is allowed and goes after non-null labels within the same numeric group. Wrapping the entire row comparator with `nullsLast` would instead permit null rows. Neither choice automatically supplies the other choice.

A natural String comparison is lexicographic UTF-16 order, not locale-aware name collation and not numeric order for strings of digits. For a product that needs language-aware collation, choose and freeze the appropriate rule before sorting. The library uses String order because that is its stated contract.

## Equality and sorted collections

With `INPUT_ORDER`, `(1,90,a)` and `(1,90,z)` compare as zero although the records are unequal. That is valid for retaining ties during sorting. A TreeSet with the same comparator would treat them as the same ordering key and retain only one. Choosing a comparator for a sorted set therefore also chooses its key-equivalence policy. Do not reuse a sorting comparator blindly.

Keep comparison keys immutable while sorting. A comparator that reads live scores from a map can change its answer midway. Copy or decorate the keys first. Catching an exception from sorting is not a correctness strategy: violation detection is optional, and bad comparators need not always throw.

## Test laws as well as final examples

Check `sign(compare(a,b)) == -sign(compare(b,a))`. For a<=b and b<=c, check a<=c. For a==b under the comparator, compare both against c and require equal signs. Include extremes, null label ties and equal numeric values with different labels. Then compare the whole output against a reference and verify that input and multiplicity remain unchanged.

The [JUnit checks](../src/test/java/atlas/sorting/MultiKeyOrderingTest.java) do both. Examples alone can miss a comparator that fails only on a three-row cycle or an overflow boundary. Exhaustive small law checks complement seeded larger examples; neither should be called a proof for arbitrary user-written comparators.

[Stable ties](stability-and-explicit-ties.md) | [Worked decisions](../worked-examples/multiple-key-decision-ledger.md)


## Template implementation

This is the complete comparator method from the linked compiled class, not a separate class. Choose the primary key and direction first, then add only required tie keys. A null label policy is applied only after numeric ties.

```java
public static Comparator<Row> comparator(Tie tie) {
        Objects.requireNonNull(tie, "tie");
        Comparator<Row> order = Comparator.comparingInt(Row::group)
                .thenComparing(Comparator.comparingLong(Row::score).reversed());
        if (tie == Tie.LABEL_ASCENDING) {
            order = order.thenComparing(Row::label,
                    Comparator.nullsLast(Comparator.naturalOrder()));
        }
        return order;
    }
```
