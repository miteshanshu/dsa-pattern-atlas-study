# First unique character, two-pass trace

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Count first, select second

Use `loveleetcode`. The first pass counts all 12 positions before deciding which one wins. The table below groups equal updates to keep it readable. It records complete multiplicities, not the order in which a HashMap might later visit its keys.

| Value | Count | Result |
| --- | --- | --- |
| l | 2 | both occurrences fail |
| o | 2 | both occurrences fail |
| v | 1 | singleton at offset 2 |
| e | 4 | all occurrences fail |
| t | 1 | later singleton |
| c | 1 | later singleton |
| d | 1 | later singleton |

The sum 2+2+1+4+1+1+1 is 12. This sum is a useful count check, but it does not prove that counts were assigned to the right values. The tests compare each result to direct equality checks as well.

![Diagram: loveleetcode rejects two repeated values before v](../05-strings/diagrams/unique-character-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Input loveleetcode] --> B[Counts l2 o2 v1 e4 t1 c1 d1]
 B --> C[Offset zero l: reject]
 C --> D[Offset one o: reject]
 D --> E[Offset two v: accept]
 E --> F[Later singleton t does not win]
```

</details>

[Editable source](../05-strings/diagrams/unique-character-trace.mmd).

## Selection states

At index 0, l has count 2, so the algorithm advances. At index 1, o also has count 2. At index 2, v has count 1. That is the first successful position, so the method returns 2. No later scan is needed to certify uniqueness, because the first pass already reached the end.

Suppose the code decremented l's count at index 0. By its later occurrence it might look like a singleton in the suffix. That would answer a different question. The second pass only reads the completed table. The table remains a description of the entire input throughout selection.

For `aabb`, all four selection positions have count 2, so the method reaches the end and returns -1. For empty input, both loops have zero iterations and -1 follows without indexing. For `a`, the count pass records one and selection returns zero. These states prevent confusing a missing result with a real first position.

## Why early prefix decisions fail

Read `abca` from left to right. After the first a, its prefix count is one. After b, both a and b are prefix singletons. After c, all three are. The final a invalidates the earliest candidate. Global counting finishes with a2, b1 and c1; the answer is b at index 1. A method that commits to the first prefix singleton returns the wrong value.

With `aaab`, a has odd count three. A toggle set can leave it present after the third occurrence, which is not the same as appearing exactly once. Exact multiplicities or an explicit repeated state are necessary.

## Different equality, different valid offset

The demo builds three decoded values, U+1F600, U+1F601 and U+1F600. Each occupies a surrogate pair. Their starting UTF-16 offsets are 0, 2 and 4. Decoded counts are two for U+1F600 and one for U+1F601, so codePointOffset returns 2.

Under unit equality, the shared high surrogate occurs three times. The first value's low surrogate occurs twice. The middle value's low surrogate occurs once at unit index 3, so unitIndex returns 3. This is an intended difference, not an off-by-one error. After two repeated supplementary values and a unique `a`, codePointOffset returns 4 rather than decoded ordinal 2.

The [tests](../05-strings/src/test/java/atlas/strings/FirstUniqueTest.java) reproduce these states, then compare seeded arbitrary-unit and surrogate-heavy strings against a separate manual decoder. See the [main lesson](../05-strings/notes/08-first-non-repeating-character.md) for the contract and the [practice guide](../problem-sets/first-unique-character.md) for the narrower lowercase exercise.
