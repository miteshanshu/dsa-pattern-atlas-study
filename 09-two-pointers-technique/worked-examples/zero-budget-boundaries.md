# Read the zero and empty-window boundary ledger

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/19-count-subarrays-under-valid-constraints.md)

## Follow positions rather than unique values

The demo uses values [0,2,0,3] and an upper sum budget of 2. Number the positions 0 through 3. A range [0,2] means three values, not the pair of values 0 and 2. All endpoints in this lesson are inclusive. An empty diagnostic range is represented by left=right+1.

At right 0, insert zero. left remains 0 and sum is 0. The single valid start is 0. Add 1, total 1. The counted interval is [0,0].

At right 1, insert 2. sum becomes 2, so the loop does not shrink. Starts 0 and 1 are valid. The new intervals are [0,1] and [1,1]. Add 2, total 3. Counting only the complete current range would miss one answer here.

At right 2, insert zero. sum stays 2. Starts 0,1,2 are all valid. The new intervals are [0,2], [1,2] and [2,2]. Add 3, total 6. The all-zero singleton at index 2 and the all-zero singleton at index 0 are different intervals.

At right 3, insert 3. The state sum becomes 5. Remove the zero at index 0, leaving sum 5 and left 1. Remove 2 at index 1, leaving sum 3 and left 2. Remove the zero at index 2, leaving sum 3 and left 3. Remove the 3 at index 3, leaving sum 0 and left 4. There is no nonempty valid suffix ending at 3. Add 0, keeping total 6.

This last step is why the loop must allow the singleton to be removed. Stopping just because left==right would leave the invalid singleton [3,3] in the state. It is also why zero removals still advance the pointer: a sum that does not change is not a reason to repeat the same removal.

## Actual compiled output

[ValidSuffixDemo](../src/main/java/atlas/twopointers/ValidSuffixDemo.java) prints:

```text
right=0 left=0 sum=0 added=1 total=1
right=1 left=0 sum=2 added=2 total=3
right=2 left=0 sum=2 added=3 total=6
right=3 left=4 sum=0 added=0 total=6
sum exactly 2 = 4
product below 100 = 8
score below 10 = 6
```

The first four lines come directly from traceSumAtMost. The remaining lines are independent query calls, not additional trace states. Run from the repository root:

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ValidSuffixDemo
```

Use Java 17. The Maven command compiles the module and runs its tests. This command is a reproducible local check, not a claim that a remote service accepted a submission.

## Check the six answers independently

The valid index intervals are [0,0], [0,1], [0,2], [1,1], [1,2] and [2,2]. Their sums are 0,2,2,2,2,0. Nothing ending at index 3 qualifies because that value alone exceeds the budget and earlier values cannot reduce its sum. The endpoint groups contain 1,2,3,0 members, so they neither overlap nor omit any valid interval.

For exact sum 2, discard the two zero-sum singletons from these six. The four remaining intervals are [0,1], [0,2], [1,1] and [1,2]. Equivalently atMost(2)=6 and atMost(1)=2, giving 4. This uses nested integer sum families. It does not mean that all suffixes of a sum-exactly-2 range also sum to 2.

## A zero budget is not a zero answer

For [0,0,1,0] and budget zero, contributions are 1,2,0,1, giving 4. The valid intervals are [0,0], [0,1], [1,1] and [3,3]. At the value 1 the loop empties the window. At the next zero it starts a new valid suffix; it does not recover intervals crossing the 1. Extension cannot make those discarded starts valid again because later values are nonnegative.

For 100,000 zeros and budget zero, every nonempty interval qualifies. The count is 100000*100001/2=5,000,050,000, which does not fit int. No large list is required to return that count. The test checks the numeric result, not a materialized collection of those intervals.

## Negative budget and trace semantics

For any nonnegative input and budget -1, there are no qualifying nonempty ranges. The checked trace still emits one row per endpoint. Each insertion is fully removed, giving left=right+1, sum=0, added=0 and total=0. The empty diagnostic sum zero does not satisfy sum<=-1. Its role is to describe the empty retained state, not to certify a valid empty answer.

The trace is a detached list of immutable numeric records. It does not retain the input array. Changing the array after the call cannot change an earlier row. Concurrent changes during the call are outside the contract. Tracing is capped at 256 input values and uses O(n) output storage; a normal count uses O(1) auxiliary state. See the [full contract](../explanations/valid-suffix-contract.md).

For revision, explain the four removals at the last endpoint, identify exactly what changes when an outgoing zero is removed, and reconstruct the answer without reading the final total. Then predict the trace for an empty array, a singleton above budget and a negative budget before running the demo.


## Visual reasoning

![Diagram: Read the zero and empty-window boundary ledger](../diagrams/zero-budget-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Values: 0, 2, 0, 3
Budget: 2] --> B[Right 0, left 0, sum 0
Add 1, total 1]
 B --> C[Right 1, left 0, sum 2
Add 2, total 3]
 C --> D[Right 2, left 0, sum 2
Add 3, total 6]
 D --> E[Right 3: remove positions
0, 1, 2 and 3]
 E --> F[Empty: left 4, sum 0
Add 0, total 6]
```

</details>
