[Stack](../README.md) | [Repository root](../../README.md)

# The rule that spends a removal

## The invariant

The stack holds the digits that are still candidates for the kept number, and they rise from the bottom to the top. The top is the digit that the next arrival can replace, which is the last digit that is still improvable.

## The loop

For each digit:

- Read it and count the read.
- While the budget is positive, the stack is not empty and the top is larger than this digit, pop the top and spend one removal.
- Push this digit and count the push.
- At the end, spend whatever budget is left on the last digits, which means dropping that many from the top of the stack.

The comparison is strict, so equal digits stay. Two equal digits cannot be improved by dropping either one, because the number they spell is the same either way, and keeping both spends no budget.

## Why the pop is the right choice

Suppose the top is larger than the arriving digit. The top sits at an earlier place than the arrival, so replacing it with a smaller digit makes the number smaller at that place, and every digit after it is worth less than that one place. No arrangement of the remaining budget can make a bigger improvement, so spending a removal here is never wrong.

## Why the budget has to run out

Every eviction costs one of the k removals, and the row must remove exactly k digits. If the pass kept evicting past the budget it would remove too many, and if it stopped early it would leave the number larger than it has to be. The leftover budget at the end is spent on the tail because a rising number's only improvable digits are the last ones.

## Why the leftover digits come off the top

The stack is the kept number in order, so dropping a suffix means popping the top repeatedly. That is the same pop, done after the read instead of during it, and it is why the removals reported by the pass are the pops plus whatever is left of the budget.

## Why leading zeros are trimmed afterwards

Trimming during the pass would confuse the stack, because a zero at the front is still a digit that can evict a larger one behind it. So the pass keeps every digit it can and the trim happens once, at the end, on the kept string, with a single zero standing for an empty result.

## What the rule cannot do

It gives the smallest number, not the set of removals that produced it. A question that asks which positions were removed needs the indices on the stack, and a question that asks for the largest number flips the comparison.

![Diagram: A smaller digit evicts](../diagrams/kd-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep digits in order"]
 A --> B["A smaller one evicts"]
 B --> C["The budget runs out"]
```

</details>

