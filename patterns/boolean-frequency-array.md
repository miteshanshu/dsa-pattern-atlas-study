# Boolean Frequency Array

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Central idea

A known finite domain can be a direct-address membership table. `seen[index]` tells me whether that value occurred before. There is no hashing step and no count to increment. The source calls this Boolean Frequency Array. In this row its precise meaning is a presence array used for stable first-occurrence deduplication.

I choose this pattern when the equality values have a safe, small-enough index range. Lowercase English maps `a` through `z` to zero through 25. Java `char` units map directly to zero through 65535. Neither mapping represents grapheme clusters. A sparse or very large domain often fits a [HashSet](hash-set-membership.md) better.

## Recognition and preconditions

The output must retain the first occurrence of each value. Earlier occurrences never expire. The index mapping must be collision-free over all accepted values. Bounds must be checked before indexing. Null is invalid and empty input produces an empty output.

This template deliberately accepts only lowercase English. It validates every position, including a late invalid unit after the whole alphabet already appeared. A local result builder may contain a partial prefix when validation fails, but it is never returned and no caller-owned object was changed.

![Diagram: boolean frequency array](../05-strings/diagrams/boolean-frequency-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose the input domain] --> B{Lowercase English only?}
 B -->|Yes| C[26 flags with validation]
 B -->|No| D{Individual Java char units?}
 D -->|Yes| E[65536 direct flags]
 D -->|No| F[Decode values and use set]
 C --> G[Index current value]
 E --> G
 G --> H{Flag already true?}
 H -->|No| I[Set true and append]
 H -->|Yes| J[Skip without a count]
```

</details>

[Editable source](../05-strings/diagrams/boolean-frequency-array.mmd).

## Template implementation

```java
    public static String lowercaseWithFlags(String text) {
        Objects.requireNonNull(text, "text");
        boolean[] seen = new boolean[26];
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (unit < 'a' || unit > 'z') {
                throw new IllegalArgumentException("lowercase English required");
            }
            int index = unit - 'a';
            if (!seen[index]) {
                seen[index] = true;
                result.append(unit);
            }
        }
        return result.toString();
    }
```

This is the exact compiled method from [StableDistinct.java](../05-strings/src/main/java/atlas/strings/StableDistinct.java). The boolean array starts false through Java array initialization. On a first occurrence I set its flag and append immediately. I do not traverse the flags at end, because that would produce alphabet order rather than first-occurrence order.

## Why it works and terminates

After consuming a prefix, flag `v` is true exactly when value `v` has appeared in that prefix. The result contains each true value once, ordered by its first position. A false flag proves there is no earlier representative. A true flag proves one already exists. Those are the only two cases, so the decision is complete. Both branches advance the for-loop index. Unread length drops by one until termination.

For `cabca`, flags turn true for c, a and b on the first three reads. The later c and a already have representatives. Output is `cab`, not `abc`. This trace checks order as well as uniqueness. A collection of true flags alone would not encode that order.

## Brute force and alternatives

The baseline scans the original prefix before each unit. It proves the same first-position rule without a table, but repeats earlier comparisons. A HashSet removes those rescans without reserving the entire domain. The boolean method replaces membership objects with direct indexed reads and writes. It spends its full domain allocation even if the input has one value.

For arbitrary UTF-16 unit equality, [unitsWithFlags](../05-strings/src/main/java/atlas/strings/StableDistinct.java) uses `Character.MAX_VALUE + 1` slots. A 256-slot table cannot index a Java char such as U+0100. A 26-slot table cannot index `A`. A code-point method would need a different domain or set and a different traversal step. Casting a decoded code point to `char` would lose information.

## Complexity

With input length n, domain A and output length d, time is O(n + A) including zero-initialization. Membership storage is O(A); output builder and returned String use O(d). For this exact method A is 26, so it is conventional to call membership constant and total time linear in n. Keep the domain visible when comparing it with the 65536-slot generic method. Returned output is not free merely because the auxiliary membership table is constant.

All-equal input still requires reading every unit for validation. All-distinct accepted input can have at most 26 units. Invalid data throws at the first invalid position. The method does not keep a shared static table that would require resetting or locking across calls.

## Variants, common mistakes and failure conditions

Integer counts are the right variant when the problem asks for multiplicity. Clearing a flag on cancellation changes the invariant and needs a proof for the new contract. A sliding window generally needs counts or tracked positions because removing one occurrence does not imply that no other occurrence remains. Last-occurrence selection needs future information or a right-to-left pass. The [comparison](../comparisons/duplicate-removal-contracts.md) separates these cases.

Do not use a modulo index to make a table fit; unequal values could collide. Do not silently lowercase input; that changes equality. Do not stop after 26 successes if later data still needs validation. Do not iterate flags for output unless sorted domain order is the actual objective. Do not describe the boolean as a full frequency count.

## Practice and questions

[Easy String Duplicates Removal](../problem-sets/string-duplicates-removal.md) accepts both cases, so this exact 26-slot template is intentionally not its adapter. The generic unit set implementation matches that practice contract. Adapting flags requires an explicitly adequate accepted domain. No separate medium or hard variant is claimed covered by this guide.

**Why direct-address instead of hashing?** Known compact indices avoid membership objects and hash assumptions. The cost is allocating all A slots, not only values encountered.

**Can I replace the builder with scanning flags afterward?** Only if sorted domain order is required. For `cabca`, scanning flags returns `abc` and violates stable output.

**Why not skip validation when every flag is true?** The method promises to reject invalid input anywhere. A late `!` must not be silently ignored.

The revision rule is simple: establish the domain, map safely, append on first transition, and keep output order separate from table order. Related: [main note](../05-strings/notes/09-remove-duplicate-characters.md), [HashSet](hash-set-membership.md), [worked trace](../worked-examples/stable-distinct-trace.md), and [frequency note](../05-strings/notes/07-character-frequency.md).
