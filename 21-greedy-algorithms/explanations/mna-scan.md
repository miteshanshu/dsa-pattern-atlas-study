# Why the shot goes at the right end

## The claim

Sort the balloons by their right end. Take the first balloon that no shot has burst yet, and shoot at its right end. That choice is not one of several good ones: it is the only kind of shot that can be part of an answer with the fewest arrows.

## The exchange

Every answer has to hit that balloon somewhere inside it, since no earlier shot burst it. Suppose an answer shoots at some point p inside it. Move that shot to the balloon's right end r. Every balloon the shot at p burst either contains r or ends before r, and a balloon that ends before r but does not contain r would have to end before p as well, which contradicts it containing p. So every balloon the old shot burst is still burst by the new one, and the balloons that start between p and r, which the old shot missed, are burst as well. The answer with a shot at r bursts at least as many balloons with the same number of arrows.

That is the exchange argument for this row: the choice of point inside the balloon is free, and the right end is never worse, so a reading that always takes the right end loses nothing.

## Why one pass is enough

After the shot at r, every balloon that starts no later than r is burst, and every balloon that starts after r is untouched. The balloons that are left are the ones with a start greater than r, and they are still sorted by their ends, so the same argument applies to them unchanged. The scan therefore counts one shot per group of balloons that share a point, which is the fewest possible.

## What would break it

The argument needs closed intervals and a single dimension. If a balloon had to be hit strictly inside, the right end would fall outside it, and the exchange would fail. If the regions were rectangles in a plane, a point covering the first one could miss others that another point would catch, and no single end fixes the shot.

The row's tests check the claim rather than assume it: every set of one, two and three intervals with endpoints from 0 to 4 is compared with a search over every set of candidate points, and so are two hundred random sets of up to five balloons.

![Diagram: why the shot goes at the right end](../diagrams/mna-scan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The first balloon left ends at r] --> B[Any answer must hit it inside]
    B --> C[Move that shot to r]
    C --> D[It bursts at least as many balloons]
    D --> E[So the right end is never worse]
    E --> F[The rest is the same problem]
```

</details>
