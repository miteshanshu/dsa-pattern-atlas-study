# 217 Contains Duplicate

[Practice](../problem-sets/find-duplicates-practice.md) | [Main note](../notes/04-find-duplicates.md) | [Repository](../../README.md)

[Official statement](https://leetcode.com/problems/contains-duplicate/), Easy. Return whether any integer appears at least twice. The input length is at least 1 in the official problem. The general library also handles empty input.

A nested earlier-index scan is correct because it tests every possible repeated arrival against its prefix. Worst-case time is O(n^2), auxiliary state O(1). A set replaces that repeated search. Before each arrival, seen contains exactly the previous distinct values. A failed add proves an equal previous value exists. Return true; otherwise finish with false.

![Diagram: The first failed set insertion proves existence](../diagrams/duplicate-217.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read 1,2,3<br/>All insertions succeed"] --> B["Read 1 again<br/>Insertion fails"]
 B --> C["Earlier 1 exists<br/>Return true"]
```

</details>

On [1, 2, 3, 1], the first three insertions succeed and the fourth fails. On [1, 2, 3, 4], all succeed. One repeated witness is enough, so early return is correct. The method uses expected O(n) time under well-dispersed hashing and O(d) space for distinct values seen before stopping.

Java source: [native Solution](../native/duplicate-217/Solution.java). No input mutation and no arithmetic on keys are needed. Negative and extreme integers do not require offsets. Equality is not hash-code equality. A set distinguishes unequal keys that happen to share a bucket.

Do not insert first and then test contains: the current value would always be present. The add result handles this correctly. Do not sort just to check existence unless the changed order and O(n log n) cost are acceptable.

## Java implementation

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int value : nums) if (!seen.add(value)) return true;
        return false;
    }
}
```
