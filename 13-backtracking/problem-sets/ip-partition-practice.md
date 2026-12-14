[Backtracking](../README.md) | [Repository root](../../README.md)

# Practice set for Restore IP Addresses

## The three problems

- LeetCode 929, Unique Email Addresses, easy. Split each address at the at sign, drop everything from the first plus in the local part, drop its dots, and count the distinct results. The validation is on the two parts and on the local part's shape.
- LeetCode 816, Ambiguous Coordinates, medium. The text arrives as one bracketed run of digits. Cut it into two parts, then write each part as a number with or without a decimal point, keeping only the writings that have no leading zero and no trailing zero after the point.
- LeetCode 306, Additive Number, medium. The digits have to split into three or more numbers where every number after the first two is the sum of the two before it, and no number has a leading zero.

All three are free problems and none of them appears in either repository before this row.

## Why these three

The row's technique is a recursive cut where each piece has to pass a rule. The coordinate problem is the closest of the three: it cuts the digits once and then validates numbers, and its rule is about zeros at the ends rather than about a value of 255. The additive problem keeps the cut and replaces the rule with an addition that has to hold across the pieces, which is a validation over the whole sequence. The email problem keeps only the splitting and the per part rule, with no recursion at all.

![Diagram: Practice route](../diagrams/ip-partition-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["929 split at the at sign"] --> B["816 split once, write numbers"]
 B --> C["306 split, then add"]
 C --> D["Each one changes the rule"]
```

</details>

## What each solution keeps

The email class finds the at sign, cuts the local part at the first plus, removes its dots and puts the pieces back together with the domain. The coordinate class tries every cut of the digit run, writes each part every way it can be written, and keeps the pairs. The additive class chooses the first two numbers and then matches the number their sum spells at the front of the rest, using BigInteger because thirty five digits do not fit a long.

## Honest limits

None of the three restores a fixed number of octets. The email problem has no recursion, the coordinate problem cuts exactly once and validates numbers, and the additive problem cuts a variable number of times and validates by addition rather than by a per piece rule. A reader who wants the four slot walk has to read the lesson page and the ledger.

The hard forms of this technique are already covered elsewhere in the two repositories: 282 Expression Add Operators in an earlier Atlas row and 140 Word Break II in the Handbook. This row keeps two mediums instead of repeating them, and it says so rather than calling one of these three a hard problem.
