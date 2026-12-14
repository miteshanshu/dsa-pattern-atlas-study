[Backtracking](../README.md) | [Repository root](../../README.md)

# Ledger for the short text

## The text

Four digits, and one address:

```text
1 1 1 1   ->   1.1.1.1
```

![Diagram: Ledger of the short text](../diagrams/ip-partition-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call one, no pieces"] --> B["Take 1, then 1, then 1, then 1"]
 B --> C["Four pieces, no digits left: record"]
 C --> D["Back up and try 11 and 111"]
 D --> E["The digit count prunes them"]
 E --> F["Five branches pruned in all"]
```

</details>

## The walk call by call

- Call one, no pieces, at the first digit. It tries 1 and takes it, then tries 11 and takes it, then tries 111 and takes it.
- Call two, holding 1, at the second digit. It tries 1 and takes it, then 11, then 111.
- Call three, holding 1 1, at the third digit. It tries 1 and takes it, then 11.
- Call four, holding 1 1 1, at the fourth digit. It tries 1 and takes it.
- Call five, holding 1 1 1 1. The four pieces have used every digit, so the address is recorded.
- Call six, holding 1 1 11, is pruned: no digits are left and one slot is still open.
- Call seven, holding 1 11, is pruned for the same reason, and call eight, holding 1 111, is pruned too.
- Call nine, holding 11, and call ten, holding 111, are pruned as well, because three slots need at least three digits and only two and one are left.

## The counters

Ten calls, nine pieces examined, no piece refused, five branches pruned and a depth of four. The nine pieces are the three tried at call one, three at call two, two at call three and one at call four.

The published text gives nineteen calls, twenty pieces, two refused and seven pruned. Both refusals are three digit pieces that stand above 255, and the seven pruned branches are the places where the digits left could not fill the slots still open. The text 0 1 0 0 1 0 refuses eight pieces, which is where the leading zero rule shows: every piece that starts at a zero run and is longer than one digit is refused before it is placed.

## What the ledger shows

The bound does most of the work on a short text and the piece rule does most of it on a text with zeros. Both are checks that happen before a branch is walked, which is why the counters separate pieces refused from branches pruned: one counts a piece the rule rejected, the other counts a subtree the digit count refused.
