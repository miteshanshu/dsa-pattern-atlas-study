# Character Count States

[Strings](../05-strings/README.md) | [Character Frequency](../05-strings/notes/07-character-frequency.md) | [Repository root](../README.md)

## One input, two representations

Take cabca. Before processing, the lowercase array has 26 zero slots and the map is empty. The relevant array columns are a,b,c. They are not rearranged when a different value arrives first.

| Prefix | Array a,b,c | Map in first-seen order |
| --- | --- | --- |
| empty | 0,0,0 | empty |
| c | 0,0,1 | c:1 |
| ca | 1,0,1 | c:1, a:1 |
| cab | 1,1,1 | c:1, a:1, b:1 |
| cabc | 1,1,2 | c:2, a:1, b:1 |
| cabca | 2,1,2 | c:2, a:2, b:1 |

Every row sums to its processed-prefix length. More importantly, every individual count matches that prefix. The total is a useful sanity check, but swapping the a and b counts could preserve the total while corrupting the result.

![Diagram: character count states](../05-strings/diagrams/character-count-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["cabca: start a0 b0 c0"] --> B["c arrives: a0 b0 c1"]
 B --> C["a arrives: a1 b0 c1"]
 C --> D["b arrives: a1 b1 c1"]
 D --> E["c arrives: a1 b1 c2"]
 E --> F["a arrives: a2 b1 c2"]
```

</details>

[Editable source](../05-strings/diagrams/character-count-states.mmd).

## Demand versus supply

For demand aa and supply aab, the demand table has a:2. Supply has a:2,b:1. Every demand coordinate is at most its supply coordinate, so construction is possible. The extra b is allowed. Requiring identical tables would wrongly reject this case.

For demand aa and supply ab, every distinct demanded letter is present in supply, so a membership test for every demanded letter passes. Counts reveal the actual deficit: needed a:2 exceeds available a:1. One available a cannot serve both requested occurrences.

The standalone solution uses a different but equivalent state: count supply, then consume one available unit for every demand unit. Start a:2,b:1 for aab. Consume a, leaving a:1,b:1. Consume a again, leaving a:0,b:1. No negative budget is permitted. The remaining b is irrelevant.

## Unit boundaries change the table

Consider a supplementary smiling symbol followed by a. UTF-16 traversal sees its high surrogate, low surrogate and a, so three increments occur. Decoded traversal sees the supplementary numeric value and a, so two increments occur. Reverse the surrogate units and Java no longer sees a valid pair: decoded traversal now retains the two separate surrogate values.

This is why the equality unit belongs in the method name and tests. A map is not automatically a code-point map. A visible symbol can also contain multiple decoded values, such as a base letter plus combining marks. No grapheme-cluster promise is made here.

## Independent checks and boundaries

The baseline rescans the complete string once for each new distinct unit. It does not share the optimized update loop. Tests compare these outputs on all ternary strings through length eight and on seeded arbitrary UTF-16 inputs. Decoded tests manually pair numeric surrogate ranges, independently of codePointAt.

Empty input returns no observed map keys. The lowercase array still contains all 26 zero slots. At the other extreme, a repeated letter can have count 100000, requiring an int rather than a char counter. One test also visits every possible UTF-16 unit value in the unit-counting contract.

[Array guide](../patterns/character-counting-array.md), [map guide](../patterns/character-frequency-map.md), [comparison](../comparisons/character-count-array-vs-map.md) and [practice](../problem-sets/character-frequency.md) connect the states to implementations. This trace does not complete the later First Non-Repeating Character row.
