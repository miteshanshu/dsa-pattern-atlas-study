# Check Isomorphic Strings

[Hashing](../README.md) | [Repository root](../../README.md)

## Keep the repeated-position structure

Two sequences are isomorphic when I can consistently rename their symbols without moving any position. For [7,4,4,7] and [-2,9,9,-2], 7 always becomes -2 and 4 always becomes 9. The actual symbol values do not matter. Their equality pattern does: positions 0 and 3 match, positions 1 and 2 match, and those two groups stay distinct.

This is source 08.14, mapped to Bidirectional Hash Mapping. Read [HashMap basics](01-hashmap-basics.md), [canonical hashing](11-group-anagrams.md) and [string fundamentals](../../05-strings/README.md). This is not graph isomorphism, anagram testing or a sliding-window optimization. Later common-elements, collision, rolling-hash and custom-key source rows remain separate work.

![Diagram: Check Isomorphic Strings](../diagrams/14-check-isomorphic-strings.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Position 0: 7 paired with -2<br/>record both directions"] --> B["Position 1: 4 paired with 9<br/>a second independent pair"]
 B --> C["Position 2: 4 paired with 9<br/>reuse the same partners"]
 C --> D["Position 3: 7 paired with -2<br/>all aligned pairs agree"]
 D --> E["Pattern on both sides<br/>0 1 1 0"]
```

</details>

[Editable source](../diagrams/14-check-isomorphic-strings.mmd).

## Why a forward map is insufficient

A forward map prevents one source symbol from acquiring two targets. It rejects [7,7] paired with [2,9]. But it accepts [7,4] paired with [9,9] if I never check whether 9 already belongs to 7. Each source has one target, yet two sources collapse into one target. A reverse map detects that conflict.

For every processed position i, the maps must contain source[i] to target[i] and target[i] to source[i]. They must stay inverses on the symbols observed so far. This is a bijection between observed symbol sets, not a requirement to list every integer or every Unicode symbol. Every observed target has a corresponding source position, so no separate coverage scan is needed.

## Start with position pairs

For each pair of positions i and j, require source[i] equals source[j] exactly when target[i] equals target[j]. This condition states the whole problem without selecting a data structure. If equal source positions have different targets, a function is impossible. If unequal source positions have equal targets, an injective function is impossible.

Conversely, when every pair agrees, assign each observed source symbol the target at any one of its positions. Equal-source consistency makes that choice well-defined. The reverse implication makes the assignment injective. Every aligned position is explained. This proves sufficiency, not just a heuristic.

The nested baseline performs n(n-1)/2 comparisons on equal-length inputs in the worst case. It takes O(n²) time and O(1) auxiliary space. It is useful as an independent small-input oracle, not the choice for 50000-symbol practice inputs.

## Record only the constraints that matter

At each aligned pair a,b, inspect forward[a] and reverse[b]. An existing unequal forward target or reverse source rejects immediately. Otherwise record both directions. At the start, empty maps satisfy the invariant. Each accepted pair preserves all earlier mappings and adds only a compatible pair. At the end, the forward map explains every position and is injective because the reverse map never accepted two owners.

Any rejection is necessary: it identifies two aligned positions demanding incompatible partners. It cannot be repaired by choosing a different name later because the input already fixes both required targets. This is a constraint check, not a search over possible renamings.

The [bidirectional pattern](../patterns/bidirectional-symbol-mapping.md) separates the two failure directions. The [previous-position pattern](../patterns/isomorphic-previous-occurrence.md) stores a different kind of state that proves the same relation. These are alternatives, not consecutive stages.

## Complete compiled Java 17

The library below accepts arbitrary int symbols. Null inputs throw NullPointerException. Unequal lengths return false or Optional.empty. Two empty sequences are isomorphic and produce Optional.of(an empty map). That is different from an absent witness. No method mutates input arrays. A successful witness is a fresh immutable snapshot with no iteration-order promise. canonicalPattern returns a fresh array.

```java
package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Position-preserving bijections between observed integer symbols. */
public final class IsomorphicTokens {
    private IsomorphicTokens() { }

    /** Baseline: equality must agree for every pair of positions. */
    public static boolean byPositionPairs(int[] source, int[] target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (source.length != target.length) return false;
        for (int i = 0; i < source.length; i++)
            for (int j = 0; j < i; j++)
                if ((source[i] == source[j]) != (target[i] == target[j])) return false;
        return true;
    }

    /** A fresh immutable witness; empty Optional means no bijection exists. */
    public static Optional<Map<Integer, Integer>> mapping(int[] source, int[] target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (source.length != target.length) return Optional.empty();
        Map<Integer, Integer> forward = new HashMap<>();
        Map<Integer, Integer> reverse = new HashMap<>();
        for (int i = 0; i < source.length; i++) {
            int a = source[i], b = target[i];
            Integer priorTarget = forward.get(a), priorSource = reverse.get(b);
            if (priorTarget != null && priorTarget.intValue() != b) return Optional.empty();
            if (priorSource != null && priorSource.intValue() != a) return Optional.empty();
            forward.put(a, b);
            reverse.put(b, a);
        }
        return Optional.of(Map.copyOf(forward));
    }

    public static boolean byBidirectionalMaps(int[] source, int[] target) {
        return mapping(source, target).isPresent();
    }

    /** Partner symbols have exactly the same previous occurrence position. */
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

    /** First new symbol gets 0, the next gets 1. The output is detached. */
    public static int[] canonicalPattern(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> names = new HashMap<>();
        int[] out = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            Integer name = names.get(tokens[i]);
            if (name == null) { name = names.size(); names.put(tokens[i], name); }
            out[i] = name;
        }
        return out;
    }

    /** Java char values are symbols here, including individual surrogates. */
    public static boolean byUtf16Units(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        return byBidirectionalMaps(source.chars().toArray(), target.chars().toArray());
    }

    /** Decodes surrogate pairs; unpaired surrogates remain integer symbols. */
    public static boolean byDecodedCodePoints(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        return byBidirectionalMaps(source.codePoints().toArray(), target.codePoints().toArray());
    }
}
```

## Trace both success and failure

For [7,4,4,7] and [-2,9,9,-2], first record 7:-2 and -2:7. Then record 4:9 and 9:4. The last two positions reuse these exact pairs. For [7,4] and [9,9], the first pair reserves target 9 for source 7. At index 1, source 4 has no partner, but reverse[9] is 7, not 4. Reject before overwriting that evidence.

For [7,7] and [2,9], the conflict is the other direction. forward[7] is already 2 when index 1 asks for 9. A plain set of used targets is enough only when combined with a consistent forward map. A target set alone forgets which source owns each target.

The [worked ledger](../worked-examples/isomorphic-binding-ledger.md) follows successful bindings, collisions and the actual demo output. Try [1,1,2,2] against [8,9,8,9]. Both have the same frequency multiset and two distinct symbols, but their position partitions differ.

## Costs and symbol boundaries

For n aligned tokens and d distinct observed symbols, the map methods take expected O(n) time under appropriate hash dispersion and O(d) retained map state. Each position performs a bounded number of lookups and writes. mapping also copies the successful forward map in O(d) time and space. The Boolean convenience method uses that witness implementation, so it pays that copy too. It is still expected linear, not allocation-free. Map behavior is not an unconditional worst-case constant-time promise.

byPreviousPositions avoids a witness copy but retains two maps. canonicalPattern takes expected O(n) time, O(d) map state and O(n) returned output. The two String wrappers materialize symbol arrays, so they add O(n) temporary storage even if d is small. Empty and unequal-length early results do not change the worst-case bounds.

Java char values are UTF-16 units. codePoints combines a valid surrogate pair and passes an unpaired surrogate through as its integer value. Neither means grapheme clusters. A pair of emoji can be two decoded symbols but four char units. Choose the contract before comparing lengths; do not reject unequal UTF-16 lengths before a decoded-symbol comparison. The [symbol-domain guide](../comparisons/isomorphic-symbol-boundaries.md) makes this difference explicit. No case folding or Unicode normalization is performed.

## Other approaches and their limits

A first-occurrence canonical pattern assigns 0 to the first new symbol, 1 to the next and so on. Equal canonical arrays prove the same positional partition. This differs from [anagram canonical hashing](11-group-anagrams.md), which intentionally discards order. Sorting symbols would destroy the information needed here. Hash codes alone are not canonical patterns because distinct patterns can collide.

Fixed arrays can replace maps when the alphabet is explicitly bounded. Use a separate seen marker or an index-plus-one encoding so symbol zero does not accidentally mean absent. A table of size 128 is not a general Java-char or decoded-code-point implementation. See the [state comparison](../comparisons/isomorphic-maps-signatures-and-counts.md).

## Edge cases and mistakes

Test empty inputs, one symbol, self-mapping, unequal lengths, one-to-many and many-to-one conflicts, repeated zeros, negative and extreme integer symbols. Check long repeated patterns and symbol counts larger than the boxed Integer cache. Compare unboxed numbers, not reference identity between two Integer objects. Earlier values at position zero need an explicit presence convention.

Do not overwrite a conflicting pair before checking it. Do not keep maps from the previous word when matching a word list. Do not accept merely because the distinct counts or frequency multisets match. A successful witness can be inspected later without being changed by another call, and its immutability is part of the API contract.

## Practice and revision

The [practice route](../problem-sets/isomorphic-mapping-practice.md) includes Easy205, Medium890 and a clearly different Hard30 multiset-window problem. Each has progressive hints, an original separate explanation, native Java and independent oracle checks. No online acceptance is claimed.

Explain why the reverse check is necessary, why pairwise equality is sufficient and why the map only covers observed symbols. Predict the first conflicting index before running code. Then explain why previous positions encode partner consistency, why anagrams are a different equivalence relation and why a decoded-symbol wrapper needs its own length check. Run `mvn -pl 08-hashing -am clean verify`, then `java -cp 08-hashing/target/classes atlas.hashing.IsomorphicTokensDemo` from the repository root.
