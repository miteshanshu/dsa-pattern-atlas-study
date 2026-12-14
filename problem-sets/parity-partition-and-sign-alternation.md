# Parity partition and stable sign alternation

[Arrays](../04-arrays/README.md) | [Main lesson](../04-arrays/notes/31-rearrange-by-sign-parity.md) | [Root](../README.md)

The two current official statements are free. 905 is Easy and 2149 is Medium. There is no forced Hard problem. Complete statements, examples and ordinary Java signatures were inspected. These adapters are original implementations, independent of the general helpers. Repository packages prevent Solution name clashes; remove the package declaration when assembling an ordinary judge class. Local tests are not online acceptance.

![Diagram: parity-sign-practice-contracts](diagrams/parity-sign-practice-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["905: any valid even-before-odd permutation"] --> B["Partition and preserve every occurrence<br/>No stability requirement"]
 B --> C["2149: alternate positive and negative<br/>Start positive and preserve each sign order"]
 C --> D["Use separate stable destination slots<br/>Balanced nonzero signs supplied"]
 D --> E["Verify four official examples locally<br/>No online acceptance claim"]
```

</details>

[Editable source](diagrams/parity-sign-practice-contracts.mmd).

## Easy 905, Sort Array By Parity

[Official problem](https://leetcode.com/problems/sort-array-by-parity/description/). Rearrange so all even integers precede all odd integers. Any valid answer is accepted. Length is 1..5000 and values are 0..5000. The statement does not require stability or in-place mutation. This particular adapter chooses mutation and returns the input reference.

### Increasing hints

1. Values need category order, not numeric order.
2. Keep a prefix of evens and scan the unread remainder.
3. When an even arrives, swap it with the start of the odd middle and extend the even prefix. The displaced odd has already been read.

### Separate original solution

Before read, `[0,nextEven)` is even and `[nextEven,read)` is odd. If the current item is even, exchange it with nextEven and increment nextEven. Otherwise leave it in the odd middle. Read advances unconditionally. All swaps preserve every occurrence. At termination the complete array satisfies the category order. Odd encounter order can change, which is permitted.

```java
package atlas.arrays.adapters.paritypartition;

public class Solution {
  public int[] sortArrayByParity(int[] nums) {
    int nextEven = 0;
    for (int read = 0; read < nums.length; read++) {
      if ((nums[read] & 1) == 0) {
        int held = nums[nextEven];
        nums[nextEven++] = nums[read];
        nums[read] = held;
      }
    }
    return nums;
  }
}
```

Time is Theta(n) for the official nonempty input and workspace O(1). A single pass examines every item even when the array is already grouped. The output aliases nums by design. General Java negative ints would also be classified correctly by the bit test, but they are outside the official 905 bounds.

### Both official examples

For `[3,1,2,4]`, the official example shows `[2,4,3,1]` and accepts other valid outputs. This adapter produces `[2,4,3,1]`:2 swaps with 3 at index 0, then 4 swaps with 1 at index 1. The test checks both category order and the sorted multiset, rather than demanding one legal permutation merely because it is printed in the statement. For `[0]`, the result is `[0]`.

### Edge cases and mistakes

Zero is even. An all-even array is unchanged apart from possible self-swaps. An all-odd array returns the same reference. Duplicate values must not disappear. A stable buffered approach is also valid but spends O(n) output storage; a site's separate stable variant must not be treated as 905's official requirement. See [the contract comparison](../comparisons/partition-stability-vs-alternation.md).

## Medium 2149, Rearrange Array Elements by Sign

[Official problem](https://leetcode.com/problems/rearrange-array-elements-by-sign/description/). Input length is even, 2..200000, with equally many positive and negative values. Magnitudes are 1..100000, so there are no zeros. Output must alternate signs, start positive and preserve original relative order within each sign. In-place modification is explicitly not required.

### Increasing hints

1. The first positive belongs at 0 and the first negative at 1.
2. Subsequent values of the same sign are two positions apart.
3. Scan in input order. Write the kth positive to 2*k and the kth negative to 2*k+1, with independent counters.

### Separate original solution

Each sign owns a disjoint set of destination indices. Balanced counts ensure there are exactly enough positions for each group. Each counter advances once per occurrence, so there are no repeated writes to a slot and no missing slots. Reading from left to right preserves encounter order within each sign. The result array is fresh, and nums is never changed.

```java
package atlas.arrays.adapters.signarrange;

public class Solution {
  public int[] rearrangeArray(int[] nums) {
    int[] result = new int[nums.length];
    int positive = 0;
    int negative = 0;
    for (int value : nums) {
      if (value > 0) result[2 * positive++] = value;
      else result[2 * negative++ + 1] = value;
    }
    return result;
  }
}
```

This adapter relies on the official preconditions instead of validating arbitrary malformed input. The reusable [StableSignAlternation](../04-arrays/src/main/java/atlas/arrays/StableSignAlternation.java) performs explicit validation, supports empty input and all int endpoints, and documents rejection. Those broader API choices are not extra official constraints.

Time is Theta(n) and returned output storage O(n); scalar workspace excluding output is O(1). This is not an in-place algorithm. No sorting or absolute value is needed.

### Both official examples

For `[3,1,-2,-5,2,-4]`, write 3 to 0, 1 to 2,-2 to 1,-5 to 3, 2 to 4,-4 to 5. The result is `[3,-2,1,-5,2,-4]`. For `[-1,1]`, write -1 to 1 and 1 to 0, producing `[1,-1]`. The [worked trace](../worked-examples/partition-boundaries-and-stable-slots.md) records counters at each write.

### Edge cases and mistakes

Do not exchange opposite-end signs without proving stability: it can reverse one sign's subsequence. Do not group all positives first, which fails alternation. Do not increment both category counters after each read. Repeated positives and negatives are allowed and still preserve occurrence order. A zero or unequal counts is not part of this official domain; do not silently define its behavior using this unchecked adapter.

## Checks and follow-up

[JUnit](../04-arrays/src/test/java/atlas/arrays/BinaryPartitionsTest.java) checks all four official examples locally, exhaustive small signed arrays for partition invariants and permutation preservation, full-int seeded arrays, stable category sequences and helper rejection without mutation. Run `mvn -pl 04-arrays -am test`. These checks do not establish submission history or online acceptance. See [Partitioning](../patterns/partitioning.md), [Two Pointers](../patterns/two-pointers-boundaries.md) and the source ledger for the assumptions behind each choice.
