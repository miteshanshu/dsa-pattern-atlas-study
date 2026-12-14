[Stack](../README.md) | [Repository root](../../README.md)

# The lesson number, one digit at a time

## The script

Seven digits, one four three two two one nine, and three removals. Each digit is read once and pushed once, and the stack rises from the bottom to the top.

## One digit at a time

- Digit zero, one. The stack is empty. Push. Kept: one. Budget: three.
- Digit one, four. The one is smaller, so nothing is evicted. Push. Kept: one four.
- Digit two, three. The four is larger, so it goes, and the budget drops to two. The one is smaller, so the pass stops. Push. Kept: one three.
- Digit three, two. The three is larger, so it goes, and the budget drops to one. The one is smaller. Push. Kept: one two.
- Digit four, two. Equal digits do not evict, so it is simply pushed. Kept: one two two.
- Digit five, one. The two is larger, so it goes, and the budget drops to zero. The next two is larger too, but the budget is gone, so the pass stops. Push. Kept: one two one.
- Digit six, nine. The one is smaller. Push. Kept: one two one nine.

## What the ledger shows

- Seven reads and seven pushes, one per digit.
- Three pops, at digits two, three and five, which is exactly the budget.
- Four digits waiting at the end, which are the digits that no later arrival could improve.
- The leftover budget is zero, so nothing comes off the end.

## The digit worth noticing

Digit five is the one that shows the budget working. The one is smaller than both twos on the stack, but only one removal is left, so only the top two goes. The other two stays in front of the one, and the answer is one two one nine rather than one one two nine, which would have needed a fourth removal.

## Where the counts come from

The reads and the pushes are the length. The pops are the budget when the budget runs out during the pass, and the length minus the kept length when it does not. The waiting digits are the pushes minus the pops, which is the kept number's length once the leading zeros are trimmed.

![Diagram: Seven digits, three pops](../diagrams/kd-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven digits"]
 A --> B["Seven pushes"]
 B --> C["Three pops"]
 C --> D["Keeps 1219"]
```

</details>

