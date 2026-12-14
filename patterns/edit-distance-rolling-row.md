# Edit distance with one rolling row

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: Save old above before overwriting](../05-strings/diagrams/edit-distance-rolling.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Before cell j: row j is old above] --> B[Save above = row j]
 B --> C[diagonal holds old row j-1]
 C --> D[row j-1 holds new left]
 D --> E[Compute new row j]
 E --> F[Set diagonal = saved above]
 F --> G[Advance j]
```

</details>

## Compress storage, not meaning

Start with the proven two-dimensional recurrence. Compression is safe because a cell depends only on above, left and diagonal. It does not reduce the number of computed states. Before updating column `j`, the row entry at `j` is old above, the entry at `j-1` is new left, and `diagonal` is old diagonal.

Read old above into a local variable before overwriting the array. After computing the new value, move saved above into diagonal. On the next column, that value is exactly the prior row's preceding column. This invariant is the reason the update works, rather than a trick to memorise.

## Template context

The runnable library validates both strings and uses symmetry to put the shorter string along the row. The swap changes memory use, not the returned unit-cost distance. An asymmetric weighted metric cannot make that swap without also changing operation costs.

## Template implementation

```java
    public static int distanceRolling(String source, String target) {
        validate(source); validate(target);
        // Distance is symmetric. Put the shorter input along the allocated row.
        String a = source, b = target;
        if (a.length() < b.length()) { a = target; b = source; }
        int[] row = new int[b.length() + 1];
        for (int j = 0; j < row.length; j++) row[j] = j;
        for (int i = 1; i <= a.length(); i++) {
            int diagonal = row[0];
            row[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                int above = row[j];
                row[j] = a.charAt(i - 1) == b.charAt(j - 1) ? diagonal
                        : 1 + Math.min(diagonal, Math.min(above, row[j - 1]));
                diagonal = above;
            }
        }
        return row[b.length()];
    }
```

## Trace one overwrite

For `cat` against `cut`, before source row `a`, the row is `1,0,1,2`. Set the new boundary to two while preserving old boundary one as diagonal. At column `c`, save old above zero and compute one. Now diagonal becomes zero. At column `u`, the mismatch uses diagonal zero, above one and new left one, producing one. If diagonal were assigned the newly written left value, this replacement would incorrectly cost two.

Storage is `O(min(m,n)+1)` integers. Time stays `O((m+1)(n+1))`, including initialization and empty cases. This method returns only the distance. The [alignment method](../05-strings/src/main/java/atlas/strings/EditDistance.java) uses a full table because predecessor costs are needed while walking backward. Do not pretend that a single final row contains the discarded choices.
