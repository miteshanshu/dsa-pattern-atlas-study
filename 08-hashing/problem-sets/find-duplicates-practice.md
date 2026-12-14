# Find duplicates practice

[Main note](../notes/04-find-duplicates.md) | [Hashing chapter](../README.md) | [Repository](../../README.md)

The official statements and Java signatures were checked for these exercises. The solutions are original and do not claim personal submissions. Read the constraints before choosing a familiar hash collection.

![Diagram: Practice adds stronger contracts to duplicate detection](../diagrams/find-duplicates-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["217 Easy<br/>Exact equality; existence"] ~~~ B["442 Medium<br/>Positive values 1 through n<br/>Constant auxiliary space"]
 B ~~~ C["220 Hard<br/>Index and value distance"]
```

</details>

## Easy: 217 Contains Duplicate

[Official problem](https://leetcode.com/problems/contains-duplicate/) | [Solution](../solutions/duplicate-217.md)

Any repeated value is enough. A HashSet stores the processed prefix's distinct values. Hint 1: the inner loop of the quadratic scan is only asking about earlier membership. Hint 2: use the boolean result of add. Hint 3: return on the first failed insertion. Expected O(n) time, O(d) space. No counts or output ordering are required.

## Medium: 442 Find All Duplicates in an Array

[Official problem](https://leetcode.com/problems/find-all-duplicates-in-an-array/) | [Solution](../solutions/duplicates-442.md)

The values lie in 1 through n, and appear at most twice. The required final algorithm uses O(n) time and constant auxiliary space excluding output. A map or set is a useful baseline but does not meet that space requirement. Hint 1: each value names an index. Hint 2: record visitation in the sign at that index. Hint 3: use absolute values because previous marks may have changed an arrival's sign. The supplied solution restores the input after the scan. Do not apply it to arbitrary int values.

## Hard: 220 Contains Duplicate III

[Official problem](https://leetcode.com/problems/contains-duplicate-iii/) | [Solution](../solutions/duplicate-range-220.md)

Two distinct positions must be close in index and value. Exact lookup is insufficient when valueDiff>0. Hint 1: expire positions that are too old. Hint 2: integer buckets of width valueDiff+1 turn close values into same-or-adjacent bucket candidates. Hint 3: widen before addition and subtraction, and use floor division for negatives. Expected O(n) time with bounded hash state. This is a deliberate extension beyond exact equality.

Revision: which problem allows early exit? Which needs all outputs? Which changes input temporarily? Which breaks if negative division truncates toward zero? Which cannot meet its required memory bound with a global HashSet?
