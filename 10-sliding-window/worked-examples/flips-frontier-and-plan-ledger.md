# Ten repaired windows and the final flip plan

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Follow the Java demo

Input is [1,0,1,1,0,0,1,1,1,0], budget 2. Coordinates are zero-based and ranges are half-open. The demo prints every repaired Step, then best, plan, capped diagnostics and a separate lazy contrast.

| right | left after repair | zeros | removed |
| --- | --- | --- | --- |
| 0 | 0 | 0 | 0 |
| 1 | 0 | 1 | 0 |
| 2 | 0 | 1 | 0 |
| 3 | 0 | 1 | 0 |
| 4 | 0 | 2 | 0 |
| 5 | 2 | 2 | 2 |
| 6 | 2 | 2 | 0 |
| 7 | 2 | 2 | 0 |
| 8 | 2 | 2 | 0 |
| 9 | 5 | 2 | 3 |

Best lengths after those ten steps are 1,2,3,4,5,5,5,6,7,7. The corresponding improvements end at exclusive positions 1,2,3,4,5,8,9. At right 6, [2,7) ties length 5 but starts later than [0,5), so best stays [0,5).

## The two expensive repairs

At right 5 the new zero raises cost from 2 to 3. Removing bit 1 at index 0 leaves three zeros. Removing zero at index 1 reduces cost to 2 and left becomes 2. This one iteration removes two elements, not two zeros. Recording the candidate before those removals would admit an illegal six-item range.

At right 9, zeros at 4,5,9 exceed budget. Starting from left 2, remove ones at 2 and 3, then the zero at 4. Left becomes 5, current length is 5 and best remains [2,9) of length 7. Its flip positions are [4,5], which turn [1,1,0,0,1,1,1] into seven ones.

The zero-block view gives the same candidates [0,5), [2,9) and [5,10). This is independent reasoning over excluded zeros, not a second hand-picked expected answer.

## Cap and lazy contrasts

trace(input,2,1) retains the first Step only but inspected is 10 and best is still [2,9). A cap cannot stop validation or scanning. Empty input produces no steps. All-zero input with k=0 can repair to an empty current range after every append while keeping canonical empty best.

For a separate [1,1,0,0] and k=0, lazyLength prints 2. Its final conceptual interval is [2,4), not a valid answer. sliding returns the actual [0,2) witness. These outputs teach different interface promises. Read the [lazy proof](../patterns/flips-lazy-length-invariant.md) before changing while to if.

## Visual reasoning

![Diagram: Ten repaired windows and the final flip plan](../diagrams/flips-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["right 4: left 0, zero cost 2, best length 5"] --> B["right 5: third zero arrives"]
B --> C["Remove index 0 one; still invalid"]
C --> D["Remove index 1 zero; left becomes 2"]
D --> E["right 8: [2,9) reaches length 7"]
E --> F["right 9: repair left to 5; keep best [2,9)"]
F --> G["Flip original indices 4 and 5"]
```

</details>

The [editable diagram](../diagrams/flips-ledger.mmd) and [SVG export](../diagrams/flips-ledger.svg) keep this argument separate from the other guides.
