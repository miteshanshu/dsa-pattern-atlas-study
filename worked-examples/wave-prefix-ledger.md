# Wave prefix ledger

[Wave note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md) | [Sorting chapter](../07-sorting-algorithms/README.md) | [Repository](../README.md)

The target is valley-first and non-strict. A correct prefix has alternating edges, not a globally sorted range. Start with `[3,5,2,1,6,4]`. The input is copied for this diagnostic ledger; production repair can mutate directly.

![Diagram: Every repair decision](../07-sorting-algorithms/diagrams/wave-prefix-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Indices 1 and 2: keep<br/>3, 5, 2, 1, 6, 4"] --> B["Index 3: lower the valley<br/>3, 5, 1, 2, 6, 4"]
 B --> C["Index 4: raise the peak<br/>3, 5, 1, 6, 2, 4"]
 C --> D["Index 5: keep<br/>Every prefix edge remains safe"]
```

</details>

At right index 1, need 3 <= 5. Keep the pair. Array: `[3,5,2,1,6,4]`.

At right index 2, need 5 >= 2. Keep the pair. Array: `[3,5,2,1,6,4]`.

At right index 3, need 2 <= 1. Swap indices 2 and 3. Array: `[3,5,1,2,6,4]`.

At right index 4, need 2 >= 6. Swap indices 3 and 4. Array: `[3,5,1,6,2,4]`.

At right index 5, need 2 <= 4. Keep the pair. Array: `[3,5,1,6,2,4]`.

At right index three, the swap lowers the previous valley from 2 to 1. The preceding 5 >=1 relation remains safe. At right index four, it raises the previous peak from 2 to 6. The preceding 1 <=6 relation remains safe. That is the prefix-preservation proof made concrete. The final output is neither ascending nor descending and still contains all six original values.

Run `AlternatingOrderDemo` after compiling the sorting module to print the actual owned trace and a strict duplicate example. `AlternatingOrder.trace` saves full lists after every edge, refuses more than 48 values, and freezes both nested snapshots and the outer step list. Mutating the input afterward cannot edit the trace. Its quadratic snapshot storage is deliberate and separate from the linear production algorithm.

For strict input `[1,1,2]`, the non-strict loop can leave an equality. The sorted strict construction produces `[1,2,1]`. For `[1,2,2]`, strict construction fails and the library input remains unchanged. This is why checking only the multiset and non-strict predicate would miss a wrong strict solution.

The virtual order for six positions is 1,3,5,0,2,4. It is a read/write view, not a physical preliminary permutation. A three-way partition must inspect an incoming unknown value again after a right-side swap. The [strict solution](../solutions/wave-strict-324.md) explains why its sorted baseline and the expected-linear library alternative have different time and storage claims.
