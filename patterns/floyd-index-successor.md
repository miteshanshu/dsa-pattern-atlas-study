# Floyd on an index-successor graph

## Central idea

A deterministic successor function turns an input into a walk. If the walk is finite and never exits, a state repeats and its future repeats too. Fast and slow pointers find a collision while keeping a fixed number of states. A second phase locates the entry of the reachable cycle.

In a constrained duplicate array, the important step is proving that this entry is a repeated array value. Cycle detection alone is not a duplicate proof. The value-to-index domain and the entry's two distinct predecessors supply the missing bridge.

## Recognition and preconditions

The tested template requires length n+1, n at least one, and every value in 1..n. Define f(i)=values[i] on indices zero through n. Every successor is a legal index. No value is zero, so the walk from zero has a positive-length tail before entering its cycle.

Null, short length and every out-of-range value are rejected before indirect reads. The entire validation pass is included in time. Input remains unchanged. The method does not validate the stronger promise that only one distinct value repeats. Under its wider checked shape it returns one reachable repeated value, not necessarily the smallest or earliest. The official unique-repeated-value promise makes that the sole requested answer.

This guide does not apply to arbitrary signed arrays. [0,1] has no duplicate but a zero-start walk self-loops at zero. Negative and oversized values can also make indirect indexing invalid. The source label's qualification, when constraints permit, is part of the technique, not fine print.

## Template implementation

```java
  public static int findRepeated(int[] values) {
    checkShape(values);
    int slow = 0;
    int fast = 0;
    do {
      slow = values[slow];
      fast = values[values[fast]];
    } while (slow != fast);

    int fromStart = 0;
    while (fromStart != slow) {
      fromStart = values[fromStart];
      slow = values[slow];
    }
    return fromStart;
  }
```

Keep the compiled owning class and its validation helper. The template is checked as an exact excerpt of that source.

## Invariant and proof

Write x0=0 and x(k+1)=values[xk]. In phase one, after t positive rounds slow is xt and fast is x2t. The do-while loop moves first, so initial equality at zero is not mistaken for a cycle collision.

Let mu be tail length and lambda cycle length. Once slow is in the cycle, the two state positions agree when the index difference t is divisible by lambda. A suitable positive multiple occurs within O(mu+lambda) rounds, so phase one terminates with a collision. The collision index t is a lambda multiple and both states are on the cycle.

Reset fromStart to x0 while leaving slow at xt. After j one-step rounds, the two positions are xj and x(t+j). At j=mu both are the entry, because their cycle offsets differ by a whole number of laps. Before j=mu, fromStart is in the distinct tail while slow is in the cycle, so no earlier equality is possible. The second phase therefore returns the entry, not an arbitrary cycle state.

Why is this entry a repeated array value? Its predecessor at the end of the tail and its predecessor around the cycle are different indices. Both store the entry as their successor value. Therefore at least two input positions contain the returned value. The positive tail matters: without it, the claimed distinct tail predecessor may not exist.

If exactly one distinct value repeats, this witness identifies that value. If several values repeat, the reachable entry is still a repeated value, but the algorithm does not order every repeated value or enumerate all of them. State the wider helper contract rather than silently assuming uniqueness was checked.

## Detailed dry run

For [1,3,4,2,2], the zero-start walk is 0,1,3,2,4,2,4 and so on. Tail states are zero, one and three; the cycle is two and four. The first-phase pairs are (1,3), (3,4), (2,4), (4,4). The first collision is four, which is not the repeated array value.

Reset fromStart to zero. With slow still at four, one-step pairs become (1,2), (3,4), then (2,2). Return two. Indices three and four both store two, giving the direct duplicate witness.

The minimum valid input [1,1] has a tail from zero to one and a one-state cycle at one. Phase one meets at one, and phase two moves from zero to one. Many copies of one repeated value, such as [3,3,3,3,3], also work. The official statement says two or more copies, not exactly two.

## Complexity and storage model

Let m=n+1. Shape validation takes O(m) time. Each phase follows O(mu+lambda) states, bounded by O(m), so total checked time is O(m). Its best case is also O(m) because validation scans the whole array before the walk. The method stores a fixed number of indices and uses O(1) own auxiliary space. It does not mutate input, recurse, allocate a copied array or keep visited membership.

A theoretical model that lets values grow without fixed machine-word width counts bits differently. This implementation uses fixed-width Java indices. That does not make a frequency table of m counters constant-space. Input storage is existing data; any copied or visited structure would be additional storage and must be counted.

## Failure cases and alternatives

Returning the first collision fails on the traced example. Testing equality before moving falsely stops at the common initial state. Resetting to values[0] after the first phase started at zero changes the origin and breaks this proof. Choose one consistent convention for both phases.

A set of visited states can locate a repeated state with linear memory, which may be simpler when memory is allowed. A set of input values answers broad duplicate existence without requiring a graph at all. Those are different invariants. [Frequency Array](frequency-array.md) counts a checked dense domain, at domain-sized cost. Pair comparison is read-only and constant-space but quadratic in the worst case.

Changing input values into visit marks or swapping values into homes may use constant auxiliary space, but violates an explicit no-mutation rule. Sum and XOR summaries from missing-number work also need exact multiplicities; arbitrary repeated counts do not meet that model. Do not choose a method from a shared word while dropping its proof conditions.

![Diagram: floyd index successor](diagrams/floyd-index-successor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Positive domain: zero has no incoming edge"] --> B["Walk from zero has nonempty tail"]
 B --> C["Finite successor walk enters a cycle"]
 C --> D["Positive collision index t is a cycle-length multiple"]
 D --> E["Reset one pointer to zero; both move one step"]
 E --> F["First equality is entry after tail-length moves"]
 F --> G["Tail and cycle predecessors prove repeated value"]
```

</details>

[Editable diagram source](diagrams/floyd-index-successor.mmd).

## Practice and revision

The official [Find the Duplicate Number](../problem-sets/find-the-duplicate-number.md) is the Medium exercise requiring read-only input and constant auxiliary space. Its own statement and Java signature were verified. [Contains Duplicate](../problem-sets/contains-duplicate-membership.md) is the Easy broad-domain contrast where a HashSet is natural and no index-successor graph is promised.

The tests enumerate all 296,675 small valid successor graphs through n=6, check returned multiplicity and input preservation, then add shuffled one-repeat cases, official maximum length and domain failures. These helper tests include several-repeat extensions without adding them to the official constraints. Local ordinary-instance adapter examples are not online accepted submissions.

For revision, define the function, origin, tail and cycle before writing pointer code. Prove legal indirect reads, positive tail, collision congruence, reset synchronization and the two-predecessor duplicate witness separately. Which of these fails for [0,1]? Which part proves exactly one repeated value exists? The implementation does not prove uniqueness; that is an official input promise.

[Duplicate Numbers](../04-arrays/notes/10-duplicate-numbers.md) | [Comparison](../comparisons/duplicate-membership-vs-cycle-entry.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
