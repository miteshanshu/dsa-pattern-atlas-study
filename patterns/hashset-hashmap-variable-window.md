# HashSet/HashMap + Variable Window

[Chapter](../10-sliding-window/README.md) | [Repository](../README.md)

## Central idea and exact mapping

This guide owns the exact PDF mapping for Sliding Window 10.08. A no-repeat substring needs a contiguous live range whose symbols are unique. A HashSet can remember exact live membership; a HashMap can remember latest positions. Both enforce the same earliest valid left boundary, but their stored facts and costs differ. Existing string-topic guides remain independent context, not completion of this later source occurrence.

## Recognition and preconditions

The desired range preserves original order and adjacency. Extending an invalid fixed start cannot erase its repeated pair. Deleting a prefix cannot create a duplicate. Equality must be stable and must refer to the same tokens on insert, lookup and removal. A set of Java chars is not automatically a set of Unicode scalar values or visible graphemes.

Typical tasks ask for the longest all-distinct segment, original offsets or a settled uniqueness trace. Counts, shortest covering ranges and subsequences require different state or geometry. [The complete lesson](../10-sliding-window/notes/08-longest-substring-without-repeating-characters.md) gives a full quadratic reference and both optimized implementations.

## Why it works

After each read, left is the earliest valid start for that endpoint. Earlier starts include a repeated pair whose later member has already arrived. The incoming token adds only one possible new conflict because the previous range was unique. The set removes through the old copy; the map jumps to the maximum lower bound. The suffix left behind is valid, and no larger ending-here candidate can be valid. Every answer has an endpoint, so comparing all repaired suffixes is sufficient.

## Template implementation

```java
    public static Range bySet(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Set<Integer> live = new HashSet<>();
        int left = 0;
        Range best = new Range(0, 0);
        for (int right = 0; right < tokens.length; right++) {
            while (live.contains(tokens[right])) live.remove(tokens[left++]);
            live.add(tokens[right]);
            if (right - left + 1 > best.length()) best = new Range(left, right + 1);
        }
        return best;
    }
```

## Worked example

[UniqueTokenWindow](../10-sliding-window/src/main/java/atlas/window/UniqueTokenWindow.java) is the complete token template. [DistinctRange](../10-sliding-window/native/unique-token-template/DistinctRange.java) is an exact standalone version. The [live-set guide](../10-sliding-window/patterns/unique-token-live-set.md) and [last-position guide](../10-sliding-window/patterns/unique-token-last-position.md) explain each state separately rather than hiding them behind one loop.

Read [9, 4, 6, 4, 9, 7, 6, 8]. At index 3, the previous 4 is at 1, so left becomes 2. The set removes 9 then 4, not just one item. At index 4, old 9 was at 0, so left stays 2. At index 6, old 6 was at 2, so left becomes 3. The last 8 grows the best to [3, 8), length 5. The [full ledger](../10-sliding-window/worked-examples/unique-token-ledger.md) lists every read and best range.

## Complexity, choices and limitations

Both scans are expected O(n) under hashing assumptions. The set uses live-key memory, while the map uses historical-distinct-key memory. The map saves explicit expiry work but does not prove universally better wall-clock speed or memory. Returning offsets avoids repeated candidate copies. The scalar-text projection has its own O(m) arrays and validated Unicode contract.

For a small checked alphabet, a last-position array replaces hashing, but initialization and domain validation remain part of the cost. A true stream needs enough expiry order for set removal or absolute positions for jumps. This repository implementation is a batch array snapshot computation, not a concurrent streaming service.

## Variants, mistakes and failure conditions

Never move left backwards on stale history. Never leave expired values in a supposedly live set. Never count live distinct values using a set after allowing repeated tokens. At-most-K frequency shrinking, exact-K differences and minimum required-cover counters have their own validity and answer timing. Signed sum thresholds do not inherit this proof. Sorting would change contiguous positions.

Use the [state comparison](../10-sliding-window/comparisons/unique-token-versus-counted-windows.md) to choose between membership, last positions, frequencies and requirements. [The practice route](../10-sliding-window/problem-sets/unique-substring-practice.md) separates direct uniqueness from nearest-equal distance and exact-K counting. Related [expand-shrink](expand-shrink-technique.md) reasoning explains why a discarded start stays irrelevant, but each objective still needs its own argument.


## Visual explanation

![Diagram: HashSet/HashMap + Variable Window](../10-sliding-window/diagrams/hashset-hashmap-variable-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Contiguous no-repeat objective] --> B[Find earliest valid start]
 B --> C[Option one: set of live members]
 C --- D[Expire through old occurrence]
 D --- E[Alternative: map of latest positions]
 E --> F[Jump past live conflict without moving backwards]
 F --> G[Both keep the same earliest valid suffix]
```

</details>

[Editable diagram source](../10-sliding-window/diagrams/hashset-hashmap-variable-window.mmd).
