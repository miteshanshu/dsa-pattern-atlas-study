# The ledger of candidates

## Walking the cube root of twenty-eight

The integer walk starts with the range one to twenty-eight, because the answer is a floor and twenty-eight is a passing candidate for the cube. Each probe is one cube, and the comparison decides which end moves.

| Probe | Cube | Move |
| --- | --- | --- |
| 15 | 3375 | down |
| 8 | 512 | down |
| 4 | 64 | down |
| 2 | 8 | up |
| 3 | 27 | stop |

Five probes over a range of twenty-eight candidates, and the answer is three: three cubed is twenty-seven, which is inside twenty-eight, and four cubed is sixty-four, which is not.

## What the walk keeps

At every probe the walk keeps the last candidate known to pass. After the probe of two the low end is two, after the probe of three it is three, and the two ends meet at three, so the answer is the floor of the cube root rather than a rounded value.

The first probe is worth reading: fifteen is far above the root, and it fails for every degree above one, which is why the range is cut down so fast. What separates the probes of two and three is only the degree: three cubed is still inside twenty-eight and four cubed is not, so the answer is the last candidate whose power stays inside the number.

## The real walk on the same idea

The real form on twenty-seven spends a fixed sixty halvings from the range zero to twenty-seven. The answer prints as three to six decimals, and the error after sixty halvings is far below the last of them. The walk never checks whether the middle is exactly the root, because for almost every number it never is.

## The numbers the demo prints

The demo prints the cube root of twenty-seven and of twenty-eight, the square root of a quintillion, the real cube root of twenty-seven and the real square root of two, and the official answers of the two practice problems. Every number in the tables above is one of them.

![Diagram: the ledger of candidates](../diagrams/nr-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Range one to twenty-eight] --> B[Probe fifteen: down]
    B --> C[Probe eight: down]
    C --> D[Probe four: down]
    D --> E[Probe two: up]
    E --> F[Probe three: stop]
    F --> G[Answer three]
```

</details>

## Where to read next

- [Nth root](../notes/13-nth-root.md)
- [The integer half](../explanations/nr-integer.md)
- [The practice route](../problem-sets/nr-practice.md)
- [Chapter 23](../README.md)
