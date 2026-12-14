# The ledger of one combination sum search

[Backtracking](../README.md) | [Repository root](../../README.md)

## The case

The candidates are 2 and 3, the target is 5, and the search keeps the answers. The trace prints one line for every branch it takes, and the printed lines below are the exact output of `CombinationSum.trace(new int[] {2, 3}, 5)` from the lesson program.

![Diagram: Ledger of the search](../diagrams/combination-sum-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Root sum 0"] --> B
 B["Take 2 sum 2"] --> C
 C["Take 2 again sum 4"] --> D
 D["Take 2 again sum 6"] --> E
 E["Past target dead end"] --> F
 F["Skip and take 3 answer"]
```

</details>

## Reading the lines

A take branch prints `take v at index i again`, where the word again marks that the same index may be taken once more. A skip branch prints `skip v at index i`. A call that finds the target prints `answer [...]`. A call that runs past the target prints `stop at index i with sum s`.

The twenty two lines in order:

1. take 2 at index 0 again
2. take 2 at index 0 again
3. take 2 at index 0 again
4. stop at index 0 with sum 6
5. skip 2 at index 0
6. take 3 at index 1 again
7. stop at index 1 with sum 7
8. skip 3 at index 1
9. stop at index 2 with sum 4
10. skip 2 at index 0
11. take 3 at index 1 again
12. answer [2, 3]
13. skip 3 at index 1
14. stop at index 2 with sum 2
15. skip 2 at index 0
16. take 3 at index 1 again
17. take 3 at index 1 again
18. stop at index 1 with sum 6
19. skip 3 at index 1
20. stop at index 2 with sum 3
21. skip 3 at index 1
22. stop at index 2 with sum 0

## What the lines show

Lines 1 to 4 show the take branch going too far: three copies of 2 make 6, which is past the target of 5, so the call stops. Line 5 leaves the third copy of 2 out and asks for 3 instead, and line 7 shows that 2, 2, 3 already makes 7, which is past the target again. Line 9 is the skip that ends the branch of index 0 with the sum 4.

Line 12 is the only answer: after skipping 2 at index 0 and taking 3 twice, the sum is exactly 5 and the answer 2, 3 is kept. Every later line is the search finishing the branches that cannot reach the target.

## What the ledger teaches

The answer 2, 3 appears at line 12 and not before, because the search only reaches it after it has decided to leave 2 out. That is the skip branch doing its work. The dead ends are all of one kind here, a sum past the target, which is why the early stop is worth having: without it the search would walk every combination of two candidates, and the ledger would be longer with no new answer in it.

## The counts

For this case the search keeps one answer. The lesson program reports 55 calls and a depth of 4 for the four candidate case of the PDF, which is the number quoted on the notes page. The trace itself does not print a call count, because it prints the branches instead.
