# Stable Pivot Partition, keep both ordered groups

## Preserve order inside each class

[LeetCode 2161, Medium](https://leetcode.com/problems/partition-array-according-to-given-pivot/) puts values less than pivot first, equal values next, and greater values last. Original order within the less and greater classes must survive. For [9,12,5,10,14,3,10], pivot 10, the answer is [9,5,3,10,10,12,14]. Numeric sorting would give a different less group and is not a valid solution.

The official contract returns an array and does not require O(1) extra space. Our original implementation returns a fresh output buffer and leaves input unchanged. It uses three monotone writer passes. This is a buffered stable multi-class transfer, not in-place zero-gap relocation. [The comparison](../comparisons/zero-restoration-versus-stable-partition.md) explains why a zero can be recreated but an arbitrary rejected record cannot.

## Start from explicit buckets

A straightforward baseline stores three lists for less, equal, and greater, then concatenates them. It is correct because each class is appended in original order. Total time is linear; the lists and final array need linear space with larger container overhead. To remove those extra lists, allocate only the final array and rescan input once per class. Three scans are still linear, not quadratic. This is a storage-constant-factor improvement over the bucket baseline, not an asymptotic time improvement.

A constant-space insertion/rotation baseline can repeatedly pull the next class member forward while shifting intervening values. It preserves class order but may move a linear suffix for each item, giving quadratic worst time. The code below chooses simple linear output storage because the task permits it. It makes no claim that stable partition always requires a linear buffer.

![Diagram: Stable Pivot Partition, keep both ordered groups](../diagrams/stable-pivot-2161.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 9,12,5,10,14,3,10<br/>Pivot 10"] --> B["Pass 1,less values<br/>Append 9,5,3"]
 B --> C["Pass 2,equal values<br/>Append 10,10"]
 C --> D["Pass 3,greater values<br/>Append 12,14"]
 D --> E["Fresh result<br/>9,5,3,10,10,12,14"]
```

</details>

[Editable source](../diagrams/stable-pivot-2161.mmd).

## Complete native Java

```java
class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] result = new int[nums.length];
        int write = 0;
        for (int item : nums) if (item < pivot) result[write++] = item;
        for (int item : nums) if (item == pivot) result[write++] = item;
        for (int item : nums) if (item > pivot) result[write++] = item;
        return result;
    }
}
```

The [exact adapter](../src/main/java/atlas/twopointers/adapters/restoration/StablePivot2161.java) has the identical method body. Compile each native Solution separately. The official input is nonempty, pivot is present, values lie between-1000000 and 1000000, and length can reach 100000. The loop also handles empty arrays and absent pivot as local extensions, but they are not needed to justify official correctness. Null is outside the native input contract.

## Prefix proof for three passes

During the first pass, the output prefix contains exactly the less-than-pivot values in the consumed original prefix, in order. Since each input contributes at most one such value, the writer stays within allocated storage. At pass completion, all less values occupy their final leading region.

During the second pass, append every equal value without changing that leading region. During the third, append every greater value in original order. Every int satisfies exactly one of<,==,>, so each original occurrence is appended once and the final writer is n. The first and third scans preserve within-class order by visitation. No subtraction is used for comparison, so full-int local extensions do not overflow. Input is never an output destination, so no unread alias hazard exists.

## Detailed trace

With [9,12,5,10,14,3,10] and pivot 10, the first pass writes 9 at 0, 5 at 1, 3 at 2. write 3. The second pass writes 10 at 3 and 10 at 4. write 5. The third pass writes 12 at 5 then 14 at 6. write 7. Result [9,5,3,10,10,12,14]. The greater group remains 12 before 14. A Dutch-flag exchange may reorder that group, so its constant-space classification is not sufficient for this stability contract.

On [-3,4,3,2], pivot 2, the negative -3 comes first, 2 occupies the middle, and 4 must stay before 3. Result [-3,2,4,3]. An all-equal input returns equal values in fresh storage. A one-element input returns a distinct length 1 array. Repeated lesser or greater values remain occurrences, not a deduplication problem.

## Costs and revision

Three scans perform 3n class comparisons and n array assignments, excluding JVM allocation/initialization costs. Total Theta(n+1) time. The n-cell returned array uses O(n) space; loop workspace is constant. Do not call this O(1) total extra space by hiding the result allocation. A returned array is the deliverable, but the official space constraint still permits it.

Independent native checks cover 115506 official-domain cases, exhaustive ternary arrays through 9 with every present pivot, 30000 random cases, both official examples and maximum length. They verify full stable output, unchanged input, and fresh returned storage. JUnit checks the exact adapter. These local results are not online judge acceptance.

Why is numeric sorting not a baseline for this contract? It changes original order inside a class. Why can three passes be linear? Each pass is one complete scan, so costs add. Why is forward overwrite into the same array unsafe for all three groups? Earlier writes can destroy original values needed by later class scans. Why can this implementation use a buffer while 283 cannot? The official constraints differ. [Practice](../problem-sets/zero-restoration-practice.md) | [Chapter](../README.md) | [Root](../../README.md)
