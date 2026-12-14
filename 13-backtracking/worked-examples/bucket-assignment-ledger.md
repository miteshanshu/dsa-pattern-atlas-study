[Backtracking](../README.md) | [Repository root](../../README.md)

# Ledger of one list in both orders

## The list

Four, three, two, three, five, two, one with four buckets. The total is twenty, so each bucket has to hold five, and the largest number is five, which is allowed because a bucket can hold it exactly.

## The plain walk, call by call

- Call one places the four in the first bucket. The buckets read four, zero, zero, zero.
- Call two tries the three in the first bucket, which would make seven, and refuses it. It places the three in the second bucket.
- Call three tries the two in the first bucket, which would make six, and refuses it. It places the two in the second bucket, which now holds five and is full.
- Call four tries the three in the first bucket, which would make seven, and refuses it. It tries the second bucket, which is full, and refuses it too. It places the three in the third bucket.
- Call five tries the five in the first bucket, which would make nine, and refuses it. It refuses the second and the third as well, and places the five in the fourth bucket.
- Call six tries the two in the first bucket, which would make six, and refuses it. It refuses the second, which is full, and places the two in the third bucket, which now holds five.
- Call seven places the one in the first bucket, which now holds five, and every number is placed, so the walk answers yes.
- Call eight is the call that finds the last number placed and returns true up the walk.

The counters of that run are eight calls, seven placements, nine refusals and a depth of seven, which is what the demo prints.

## The pruned walk, call by call

The numbers are sorted from largest to smallest: five, four, three, three, two, two, one. The target is still five.

- Call one places the five in the first bucket, which is now full.
- Call two refuses the four in the first bucket and places it in the second.
- Call three refuses the three in the first and the second and places it in the third.
- Call four refuses the three in the first, the second and the third and places it in the fourth.
- Call five refuses the two in the first and the second and places it in the third, which now holds five.
- Call six refuses the two in the first, the second and the third and places it in the fourth, which now holds five.
- Call seven refuses the one in the first, which is full, and places it in the second, which now holds five.
- Call eight returns true up the walk.

The counters of that run are eight calls, seven placements, twelve refusals, no skipped bucket and a depth of seven, which is what the demo prints.

## What the two ledgers show

Both walks find the same split: a bucket of four and one, a bucket of three and two, another bucket of three and two, and a bucket of five. The plain walk found it without ever undoing, and the pruned walk found it without skipping a bucket, so on this list the pruning changed the order of the attempts and nothing else.

The refusals differ, twelve against nine, and that difference is worth reading carefully: the sorted order meets more full buckets early, so it refuses more often. A reader who expected the pruned walk to refuse less on every list will see here that the counters of the two walks are not comparable in one direction.

## Where the saving shows

The saving shows on a list with no answer. The list of seven fours with four buckets spends sixty five calls and sixty four placements in the plain order and five calls and four placements in the pruned one, because after the fourth four the pruned walk skips every other empty bucket instead of trying each of them in turn.

![Diagram: The ledger](../diagrams/bucket-assignment-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort largest first"] --> B["Place five in bucket one"]
 B --> C["Place four in bucket two"]
 C --> D["Two threes and two twos fill"]
 D --> E["One joins the four: five"]
 E --> F["Eight calls, no undo"]
```

</details>

## How to read a ledger

A ledger is only useful when its counters match the program's. The two runs on this page are the two lines the demo prints for this list, and the test class checks the same numbers, so a reader can rerun the demo and compare.
