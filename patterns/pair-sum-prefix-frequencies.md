# HashMap + Frequency Counting for pair sums

The map answers how many earlier positions can finish a pair with this position. It is a prefix summary, not a set of answers.

[Source lesson](../08-hashing/notes/06-count-pairs-with-given-sum.md) | [Hashing](../08-hashing/README.md) | [Repository](../README.md)

![Diagram: pair sum prefix frequencies](../08-hashing/diagrams/pair-sum-prefix-frequencies.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before j: earlier counts positions below j<br/>Total counts pairs ending below j"] --> B["Match every earlier complement<br/>Add pairs ending exactly at j"]
 B --> C["Increase frequency of current value<br/>Establish invariant before j plus 1"]
 C --> D["At end every pair has one later index<br/>Every valid pair counted once"]
```

</details>

## When this state fits

Use the pattern when one current value determines the required partner and every matching earlier occurrence contributes one result. The source contract counts i<j pairs with a fixed int target. The array may contain duplicates, negatives and zero. It is not required to be sorted. No pair consumes an element for future counting.

Before index j, earlier[v] counts positions below j with value v. For x at j, every earlier copy of target-x supplies a different left index. The lookup returns the number of new pairs, not just whether one exists. Query before adding x. After the update, the map describes the next prefix.

A HashSet answers existence. A value-to-index map keeps a witness. A value-to-frequency map keeps multiplicity. Choosing between them is an output decision. Making an existence structure larger does not make it count correctly.

## Derive and maintain the invariant

Start with no positions, an empty map and zero pairs. Assume the state is correct before j. Every valid new pair has right endpoint j and left endpoint below j. The earlier frequency of target-x counts precisely those left endpoints. Adding it introduces no pair from the future and no self-pair. Every old pair remains in the total. Recording x completes the next prefix. Each pair has a unique later endpoint, so the proof also rules out double counting.

For [2, 4, 2, 4, 4] and target 6, contributions are 0, 1, 1, 2, 2. Before the final 4, earlier[2]=2. The final 4 creates two pairs, even though both use the same value pair. The map's count is the missing information in a one-witness solution. Read the [ledger](../08-hashing/worked-examples/pair-count-multiplicity-ledger.md) for every intermediate state.

## Template implementation

This is the exact method from the compiled library. Imports and the enclosing class are available in the linked complete source.

```java
    public static long prefixFrequencies(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> earlier = new HashMap<>();
        long pairs = 0;
        for (int value : values) {
            long needed = (long) target - value;
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                pairs += earlier.getOrDefault((int) needed, 0);
            }
            earlier.put(value, earlier.getOrDefault(value, 0) + 1);
        }
        return pairs;
    }
```

[Complete compiled class](../08-hashing/src/main/java/atlas/hashing/CountPairs.java)

The complement is long before subtraction. Outside the int range, it cannot match an input key. The accumulator is long because many pairs can share the same values. Frequencies remain int because they count positions of one Java array. Null is rejected by the source method; empty input returns zero. It never changes the input.

## Costs and failure conditions

There are n lookups and n updates, with expected O(n) total time under ordinary hash dispersion and O(u) map entries for u distinct values. There is no output list. HashMap does not promise a stable key order or unconditional worst-case constant operations. A prefix count does not require either.

The update order fails if insertion comes first: [3], target 6 would count a self-pair. Returning on the first match fails because the goal is a total. Incrementing the answer by one rather than by the frequency fails for [2, 2, 4], target 6. Dividing by two fails because each pair is already counted only once. Narrowing a complement can turn an impossible partner into a legal but wrong key.

A full-frequency alternative can process each distinct value pair once, multiplying unequal frequencies and choosing two from an equal frequency. It needs an orientation rule such as value<partner. That is a different proof from the prefix method. A sorted-copy run scan is another valid alternative, with O(nlogn) time and O(n) protective-copy space. For tiny input, direct pair enumeration is clearer and uses constant state.

## Variants and practice

For a positive absolute gap k, the partner can be x-k or x+k, so query both counts. If k were zero, those are the same key and must not be counted twice. The official [Easy 2006](../08-hashing/solutions/difference-pairs-2006.md) contract guarantees k>0.

For [Medium 454](../08-hashing/solutions/four-sum-count-454.md), the summary holds sums of independently chosen positions from two arrays. There is no query-before-insertion restriction between these separate domains. For [Hard 982](../08-hashing/solutions/and-triples-982.md), it holds frequencies of ordered pair AND results, then tests compatibility with a third value. That is multiplicity compression, not arithmetic complement lookup. Ordered repeated indices are allowed by that official problem.

These examples do not complete their later source rows. They explain where the present summary idea applies and where its exact invariant changes. Revise by stating the index domain, the summary key, the stored count and the contribution rule before writing a loop.
