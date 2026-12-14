[Backtracking](../README.md) | [Repository root](../../README.md)

# Why every address appears once

## The claim

The walk records every set of four pieces that passes the rules and uses every digit, and it records each such set once.

Both halves follow from where the two gates sit. A piece is placed only when it passes the rule, so every four pieces the walk holds are a legal address of a prefix of the text. And an address is followed exactly: at each step the walk tries the piece that address uses next, that piece passes the rule, and the digit bound cannot refuse the branch, because an address of four pieces of one to three digits leaves between s and three times s digits for the s pieces still open.

![Diagram: One address, one route](../diagrams/ip-partition-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A legal address of the text"] --> B["Its first piece starts at zero"]
 B --> C["The walk tries that length"]
 C --> D["The piece passes the rule"]
 D --> E["The digits left still fit the slots"]
 E --> F["So the address is recorded once"]
```

</details>

## Why the bound removes no answer

The bound refuses a branch when the digits left are fewer than the slots open, which means at least one slot would have to hold an empty piece, or when they are more than three times the slots open, which means at least one piece would have to hold more than three digits. Neither case can be part of an address, so refusing it removes no answer and only removes work.

## Why there is only one route to an address

An address is a sequence of four piece lengths, and the walk chooses one length per call. A sequence of choices is the address, so no two different choice sequences give the same address, and the count of leaves is the count of addresses.

## What this does not cover

The argument says nothing about the order of the addresses, which follows the piece lengths. It says nothing about how many addresses a text has, which the count form asks. And it says nothing about the cost of a walk with the bound taken out, where a text of twelve digits would be walked to the end of every branch that passes the piece rule.
