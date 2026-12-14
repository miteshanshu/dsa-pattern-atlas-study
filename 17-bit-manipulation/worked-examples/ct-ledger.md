[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked Example: Thirteen Counted Three Ways

## The value and its bits

Thirteen is `01101`, so it has three ones: at positions zero, two and three.

## The three counts

```
count      step  what happened            ones so far
shift        1   low bit is one, shift             1
shift        2   low bit is zero, shift            1
shift        3   low bit is one, shift             2
shift        4   low bit is one, shift             3
clearing     1   clear bit zero                    1
clearing     2   clear bit two                     2
clearing     3   clear bit three                   3
built in     -   the machine answers               3
```

## What each count reads

- The shift count reads four positions, because the highest set bit is position three, and it adds one only when the low bit is one.
- The clearing count reads three steps, because each step removes exactly one one.
- The built-in count reads nothing and answers three, which is the number the other two had to work for.

## What the counters read

The shift count reads `steps 4 ones 3`, the clearing count reads `steps 3 ones 3`, and the built-in count reads `steps 0 ones 3`. The two loops agree on the count and differ on the cost, which is the whole point of the row.

## What the oracle reads

The oracle writes thirteen out as `1101` and counts the characters that are ones, answering three. All three counts agree with it on five hundred random values, which is the check that they are three counts of the same thing.

## What the row's code answers

The demo prints one line per count and then the oracle, and the same numbers appear in the tests:

```
shift ones 3 counters steps 4 ones 3
clearing ones 3 counters steps 3 ones 3
built in ones 3 counters steps 0 ones 3
oracle ones 3
```

![Diagram: thirteen, three ones, three costs](../diagrams/ct-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Three ones"]
 B --> C["Four shifts, three clears"]
 C --> D["No shifts for the machine"]
```

</details>
