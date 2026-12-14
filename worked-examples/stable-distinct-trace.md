# Stable distinct output, follow the first positions

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Work through banana

I start with empty output and empty membership. The first b, a and n have no representatives, so each is appended. The next a and n are not adjacent to their first copies, but membership still remembers them. The last a is skipped for the same reason. Output is `ban`.

![Diagram: stable distinct trace](../05-strings/diagrams/stable-distinct-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Input b a n a n a] --> B[Read b: append b]
 B --> C[Read a: append a]
 C --> D[Read n: append n]
 D --> E[Read a: already seen]
 E --> F[Read n: already seen]
 F --> G[Read a: already seen]
 G --> H[Return ban]
```

</details>

[Editable source](../05-strings/diagrams/stable-distinct-trace.mmd).

| Prefix consumed | New value? | Result |
| --- | --- | --- |
| `b` | yes | `b` |
| `ba` | yes | `ba` |
| `ban` | yes | `ban` |
| `bana` | no | `ban` |
| `banan` | no | `ban` |
| `banana` | no | `ban` |

At every row, output is a subsequence of the consumed input, each output unit is unique, and its selected position is its earliest original position. Those properties check both membership and order. Merely checking that output has three different letters would miss a sorting bug returning `abn`.

## The same decisions with flags

Under a checked lowercase contract, b maps to index one, a to zero and n to 13. Set those flags as they are first read. Output order is b, a, n even though the numeric indices are not increasing. Scanning the finished flags in numeric order would produce a, b, n and lose the required first-position order. The [Boolean Frequency Array guide](../patterns/boolean-frequency-array.md) gives the compiled template.

## Mixed case is different membership

For `geEksforGEeks`, the first g, e, E, k, s, f, o, r and G survive. Later E, e, k and s are skipped. The result is `geEksforG`. The lowercase and uppercase forms have different unit values, so lowercasing before deduplication would solve a different problem. A 26-slot template cannot be used unchanged for this practice input.

For `HaPpyNewYear`, first positions retain `HaPpyNewYr`. Uppercase P and lowercase p are distinct; uppercase Y and lowercase y are distinct too. The input keeps both y and Y at their first positions. This is why I verify an example rather than deriving equality rules from its spelling.

## Encoding changes what is a repeat

Take the UTF-16 units D83D DE00 D83D DE01 D83D DE00, representing three emoji values with the first repeated. Unit deduplication retains D83D DE00 DE01. It has removed repeated high-surrogate units and leaves the last low surrogate isolated. Decoded-value deduplication retains D83D DE00 D83D DE01, the two distinct complete values. Both methods follow their stated contract, but they are not substitutes.

Malformed input adds another boundary. Units `a`, D800, `a`, DC00 decode initially as a, an unpaired high surrogate, a, an unpaired low surrogate. The decoded method removes the repeated a and concatenates the retained values. Result units `a`, D800, DC00 now contain a pair. The method promises first-seen original decoded values concatenated in order; it cannot promise a later decoding sees the same sequence for malformed input. It does not normalize or repair text.

## Verify the implementation independently

The unit oracle uses `String.indexOf(unit) == i` to identify first original positions, rather than calling the optimized membership methods. The decoded oracle manually detects high/low surrogate pairs and uses a list of numeric values, rather than the implementation's `codePointAt` traversal and HashSet. Tests also check all 65536 unit values, late invalid lowercase data, null, empty, mixed case and large repeats.

The brute-force prefix implementation is a readable reference for the proof, not the large-input choice. Ten new JUnit methods test these decisions. Exhaustive ternary inputs include empty through length eight, so every short repeat arrangement is checked. Seeded arbitrary-unit and surrogate-heavy cases exercise encoding separately. See [tests](../05-strings/src/test/java/atlas/strings/StableDistinctTest.java).

**Revision question:** What single counterexample catches only comparing adjacent units? `abacb`: the required answer is `abc`, not `abacb`. What catches output from sorted membership? `cabca`: expected `cab`, not `abc`. What catches treating global repeats as forbidden values? `banana`: expected `ban`, not `b`.

Related: [main note](../05-strings/notes/09-remove-duplicate-characters.md), [contract comparison](../comparisons/duplicate-removal-contracts.md), [HashSet](../patterns/hash-set-membership.md), [practice](../problem-sets/string-duplicates-removal.md).
