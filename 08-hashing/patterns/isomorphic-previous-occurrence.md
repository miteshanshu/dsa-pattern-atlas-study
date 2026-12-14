# Previous occurrence signatures

[Hashing](../README.md) | [Repository root](../../README.md)

## Partners have matching histories

Instead of saving a source-to-target symbol, save the previous index of each symbol in its own sequence. At an aligned position, the two previous indices must match. If both symbols are new, both are absent. If they are established partners, they were last seen together.

![Diagram: Previous occurrence signatures](../diagrams/isomorphic-previous-occurrence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Source 7 4 4 7"] --> B["Prior positions<br/>absent absent 1 0"]
 C["Target -2 9 9 -2"] --> D["Prior positions<br/>absent absent 1 0"]
 B --> E["Equal prior positions at every index<br/>same repeated-position structure"]
 D --> E
```

</details>

[Editable source](../diagrams/isomorphic-previous-occurrence.mmd).

This is a different invariant from a bidirectional partner map. left[a] is a position, not a target symbol. right[b] is also a position. Comparing them with numerical equality checks whether the current symbols continue the same occurrence chain.

## Why equal histories are sufficient

Assume the processed prefixes have the same equality partition. If the current source and target are both new, they add corresponding new groups. If both have previous position j, the prefix at j already belonged to corresponding groups, so the new positions extend those same groups. If their previous positions differ, one current symbol repeats a different group or one repeats while the other is new. The partitions cannot match.

This induction initializes on empty prefixes. Thus comparing previous positions at every index is both necessary and sufficient. It is not enough to compare only the final maps, because the positional alignment is checked during the scan.

## Exact method from the tested class

The method below is extracted without changes from the compiled [library](../src/main/java/atlas/hashing/IsomorphicTokens.java). It stores zero-based indices and uses null for absence. Objects.equals compares boxed values, not reference identity. The main note contains the complete class and imports.

```java
    public static boolean byPreviousPositions(int[] source, int[] target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (source.length != target.length) return false;
        Map<Integer, Integer> left = new HashMap<>(), right = new HashMap<>();
        for (int i = 0; i < source.length; i++) {
            int a = source[i], b = target[i];
            if (!Objects.equals(left.get(a), right.get(b))) return false;
            left.put(a, i);
            right.put(b, i);
        }
        return true;
    }
```

For [5,2,5,2], the prior positions are absent, absent,0,1. For [8,8,3,3], they are absent,0,absent,2. The second position already fails. Equal final frequency counts would miss the different partition.

## Costs and fixed tables

Each position performs two gets and two puts, giving expected O(n) time and O(d) auxiliary map state. No witness map is returned. A fixed table can use index+1, leaving zero for unseen. This needs an explicit bounded domain. A char table needs the full intended UTF-16 domain, not a guessed ASCII limit. General integer symbols require maps or validated coordinate compression.

Do not compare two boxed Integer references with == or !=. Values above the cache range can be numerically equal but distinct objects. The library's Objects.equals handles absence and value equality together. The [compiled tests](../src/test/java/atlas/hashing/IsomorphicTokensTest.java) include a 500000-token repeated pattern, not only tiny cached indices.

## Canonical names are another encoding

canonicalPattern assigns the next unused integer when a symbol is first encountered. [7,4,4,7] becomes [0,1,1,0]. Equal canonical arrays imply the same equality partition. The output costs O(n) integers in addition to O(d) naming state. Never serialize variable-length numbers without separators and assume the resulting string is an unambiguous key.

These are alternatives to [partner maps](bidirectional-symbol-mapping.md). They are useful when I need pattern equality or grouping, but a canonical name does not directly tell me the actual target symbol. Use a witness map when the caller needs the renaming itself. Practice [890](../solutions/pattern-890.md), then explain why [anagram grouping](../notes/11-group-anagrams.md) intentionally loses different information.
