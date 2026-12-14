[Linked List](../README.md) | [Repository root](../../README.md)

# 2946 Matrix Similarity After Cyclic Shifts

## What the problem asks

A matrix and a number k come in, and the matrix is shifted k times: even rows shift left cyclically, odd rows shift right cyclically. The answer is whether the final matrix equals the original. The official statement is at https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/ and the method name areSimilar is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Shifting a row by its own length changes nothing, so only k modulo the row's length matters.

</details>

<details>
<summary>Hint two</summary>

Each cell can be compared with the cell that lands on it instead of building the shifted row.

</details>

<details>
<summary>Hint three</summary>

An even row shifted left by s puts the value from position j plus s at position j, and an odd row shifted right by s puts the value from position j minus s there, both wrapping.

</details>

## The approach

Every row is checked on its own. The row's length turns k into a shift, a shift of zero means the row cannot have changed, and otherwise each cell is compared with the cell that would land on it.

![Diagram: A row length names the shift](../diagrams/rt-solution-2946.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Row length names shift"]
 A --> B["Even rows shift left"]
 B --> C["Odd rows shift right"]
 C --> D["Compare each cell"]
```

</details>

## The code

```java
class Solution {
    public boolean areSimilar(int[][] mat, int k) {
        for (int row = 0; row < mat.length; row++) {
            int n = mat[row].length;
            int shift = k % n;
            if (shift == 0) {
                continue;
            }
            for (int j = 0; j < n; j++) {
                int from = row % 2 == 0 ? (j + shift) % n : (j - shift + n) % n;
                if (mat[row][j] != mat[row][from]) {
                    return false;
                }
            }
        }
        return true;
    }
}
```

## Cost

One pass over the matrix, so the time is the number of cells and the space is constant. The official constraints are at most twenty five rows and twenty five columns, values up to twenty five, and k up to fifty.

## What the tests check

All three official examples, a shift that is a multiple of the row length, a shift of zero, and two hundred random shapes against a reference that builds the shifted matrix and compares it.

## Where it fits the row

This is the row's length calculation without the cut. The row reduces k by the length of a chain and then walks to a position; here the length of a row reduces k and the position is computed by index. The shift that reduces to zero is the row's "nothing to do" case, and it is why the route needs no writes at all when k is a multiple of the length.
