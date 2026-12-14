# A distribution ledger with one unsorted bucket

[Sorting chapter](../README.md) | [Repository root](../../README.md) | [Bucket Sort](../notes/09-bucket-sort.md)

## Keep the original positions visible

Use keys `[42,7,38,7,91,15,30]` at positions 0 through 6. There are four buckets. Minimum is 7, maximum is 91 and inclusive range is 85. The map is floor((key-7)*4/85). Its bucket IDs are `[1,0,1,0,3,0,1]`.

![Diagram: bucket-distribution-ledger](../diagrams/bucket-distribution-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Output slices<br/>[0,3) [3,6) [6,6) [6,7)"] --> B["Original positions after scatter<br/>[1,3,5] [0,2,6] [] [4]"]
 B --> C["Bucket 1 inserts key 38<br/>Positions: 2, 0, 6"]
 C --> D["Bucket 1 inserts key 30<br/>Positions: 6, 2, 0"]
 D --> E["Final positions<br/>1, 3, 5, 6, 2, 0, 4"]
```

</details>

Counts are `[3,3,0,1]`. Boundaries `[0,3,6,6,7]` describe half-open slices, including empty [6,6). The cursor for each bucket begins at its start. Position 0 goes to output slot 3. Position 1 goes to slot 0. Position 2 goes to slot 4. Position 3 goes to slot 1. Position 4 goes to slot 6. Position 5 goes to slot 2. Position 6 goes to slot 5.

The resulting positions `[1,3,5,0,2,6,4]` correspond to `[7,7,15,42,38,30,91]`. The equal 7 at original position 1 still precedes the 7 at position 3. Bucket 1 is `[42,38,30]`, so distribution alone is visibly insufficient.

## Sort the local slice without crossing it

Bucket 1 starts at output position 3 and ends before 6. Insert original position 2, key 38. Original position 0, key 42, shifts right. Now the slice's original positions are `[2,0,6]`. Insert original position 6, key 30. Both 42 and 38 shift. The slice becomes `[6,2,0]`.

Other buckets need no shifts. Concatenating gives original positions `[1,3,5,6,2,0,4]` and values `[7,7,15,30,38,42,91]`. Payloads should be read using that position order rather than looked up by key, because equal keys are not unique identifiers.

## Runnable snapshots

The demo prints the two actual compiled snapshots and both final arrays. It does not pretend to expose each insertion shift. Those shifts were derived above from the local insertion loop. Trace snapshots are immutable nested lists, capped at 64 keys and 64 buckets before allocation. The two snapshots use O(n+b) retained elements, while local insertion can still take quadratic time.

```java
package atlas.sorting;
import java.util.Arrays;
public final class DistributionBucketsDemo {
    private DistributionBucketsDemo() { }
    public static void main(String[] args) {
        int[] keys = {42, 7, 38, 7, 91, 15, 30};
        var trace = DistributionBuckets.trace(keys, 4);
        System.out.println("Distributed: " + trace.distributed());
        System.out.println("Locally sorted: " + trace.locallySorted());
        System.out.println("Original positions: " + Arrays.toString(DistributionBuckets.order(keys, 4)));
        System.out.println("Sorted keys: " + Arrays.toString(DistributionBuckets.sorted(keys, 4)));
    }
}
```

Run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.DistributionBucketsDemo` after building. Expected lines are `Distributed: [[7, 7, 15], [42, 38, 30], [], [91]]`, `Locally sorted: [[7, 7, 15], [30, 38, 42], [], [91]]`, `Original positions: [1, 3, 5, 6, 2, 0, 4]` and `Sorted keys: [7, 7, 15, 30, 38, 42, 91]`.

## Change the example to test the claim

With one bucket, every key enters one local insertion sort. With many buckets, empty intervals still need traversal. With all keys equal, the inclusive range is one and all enter bucket zero without division by zero. With both int extremes, range must be computed in long. With two labeled equal keys, their position order must remain increasing. These changes isolate different obligations rather than relying on one friendly example.
