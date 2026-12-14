# Mathematical Sum, recover one absent contribution

## Central idea and recognition

If a known complete domain has total T and the received values contain every domain value except one, then T minus the received total is the missing contribution. The domain matters. For 0..n, T=n(n+1)/2. For another interval or another multiplicity model, derive the total again rather than copying a familiar expression.

Look for one missing value, a known consecutive universe, distinct received values and a read-only linear pass. The method compresses all received values into a total. That is enough only because the exact domain/multiplicity promise makes one absent contribution the only unknown. Arbitrary missing sets and repeated extras need more information.

## Preconditions

The implemented template accepts n distinct values from 0..n. It checks null and range, relies on distinctness and leaves input unchanged. Empty input returning zero is a course extension. The separate fully checked wrapper validates duplicates with linear presence storage. The template is not itself a uniqueness validator.

## Template implementation

```java
  public static int bySum(int[] nums) {
    checkRange(nums);
    long n = nums.length;
    long residue = n * (n + 1) / 2;
    for (int value : nums) residue -= value;
    return (int) residue;
  }
```

This exact method is in [MissingNumberPractice](../04-arrays/src/main/java/atlas/arrays/MissingNumberPractice.java). Keep the private range helper and owning class. It stores n as long before adding one or multiplying. The final int conversion is justified by the valid-domain answer bound, not by a generic promise that narrowing conversions cannot lose information.

## Derive the total

Write the domain 0,1,...,n once in ascending order and once in descending order. Adding corresponding terms gives n each time, over n+1 positions. Thus twice the total is n(n+1), and the total is n(n+1)/2. One of n and n+1 is even, so division by two is exact.

This derivation makes the endpoints visible. If the input length is n but the universe is 1..n with one absent, the array would have n-1 positions instead. A superficially similar statement can therefore use a different meaning of n. State whether n means array length, maximum candidate or number of expected values before applying the equation.

## Invariant and worked example

Initialize residue to the complete expected total. After i iterations, residue equals expected total minus the sum of the first i received values. The next subtraction preserves that statement for i+1. The loop terminates after n received values. Every present value has removed its own expected contribution exactly once, leaving only the absent value.

For nums=[3,0,1], n=3 and expected total=6. Subtract three to obtain residue 3. Subtract zero and keep 3. Subtract one and obtain 2. The returned value is two. Unlike cyclic placement, the array remains [3,0,1]. Unlike repeated candidate search, each actual value contributes to the arithmetic state only once after validation.

![Diagram: mathematical sum](diagrams/mathematical-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Universe 0,1,2,3<br/>Expected total 3 times 4 divided by 2 = 6"] --> B["Read 3<br/>Residue 6 minus 3 = 3"]
 B --> C["Read 0<br/>Residue remains 3"]
 C --> D["Read 1<br/>Residue 3 minus 1 = 2"]
 D --> E["Every present contribution removed once<br/>Missing contribution is 2"]
 E --> F["Distinct known domain is essential<br/>A total is not a membership table"]
```

</details>

[Editable diagram source](diagrams/mathematical-sum.mmd).

## Exact arithmetic, not wishful widening

Java int arithmetic does not automatically become long because the destination variable is long. In long expected=n*(n+1)/2 with an int n, the addition and multiplication can already have wrapped before assignment. Our code first assigns array length to a long n. Both n+1 and the product then use long arithmetic.

For n=200000, the mathematical total is 20000100000. That exceeds Integer.MAX_VALUE. The course tests this larger valid domain even though official 268 has maximum length 10000. At the maximum nonnegative int n, n(n+1)=4611686016279904256, below Long.MAX_VALUE 9223372036854775807. The halved total is smaller still. Under valid nonnegative distinct input, successive subtractions cannot go below the final nonnegative missing value. Every arithmetic state therefore represents the intended mathematical value exactly.

This is an arithmetic proof for int-indexed arrays, not an allocation promise for enormous arrays. It also does not claim that every overflowed alternative necessarily fails on every input. Modular arithmetic can make some wraparound formulations work, but they require their own proof. We avoid depending on a wraparound accident and keep the intended total explicit.

## Complexity and failure conditions

Validation and subtraction each use a linear pass, so runtime is O(n+1). Own working storage is one long residue, one long n, loop state and the input reference, all constant for Java fixed-width types. The answer is one scalar. The read-only method does not allocate a clone or a membership table.

If values repeat, they subtract more than one expected contribution while another candidate can be absent. A single leftover total is no longer guaranteed to be one missing value. Invalid [0,0] over the length-two universe yields 3, not a valid certified answer. Even when an invalid input produces a result inside the domain, the total cannot certify uniqueness.

If several values are absent, their sum does not reveal the individual candidates. For example, absent 1 and 4 have the same sum as absent 2 and 3. The exact examples depend on the surrounding multiplicities and domain, but the information loss is immediate: one total does not retain a list of memberships. Choose explicit presence storage or another fully specified algorithm instead.

## Alternatives and variants

XOR cancellation uses the same trusted single-gap domain without an arithmetic total. It pairs expected and actual contributions by bit parity. Cyclic placement uses writable home positions and makes absence visible as mismatches. A boolean presence table costs linear storage but supports repeated input and many gaps without changing the caller's array.

A running difference can interleave adding expected terms and subtracting received terms. Whether narrow arithmetic remains safe or wraparound remains correct depends on the exact evaluation and proof. That is not the implemented template here. Sum-of-squares approaches for multiple missing values have different overflow and ambiguity questions and are not silently added as completed variants.

[Missing Number](../problem-sets/missing-number.md) provides verified official examples, full Java, hints and independent tests. [Find All Numbers Disappeared in an Array](../problem-sets/find-all-numbers-disappeared-in-an-array.md) shows why one total is not enough for the repeated-input output contract. Both are Easy; no harder exercise is invented simply to fill a difficulty heading.

## Revision answers

Why derive the total from the domain endpoints? Array length and maximum candidate are not universally the same parameter. Why promote before multiplication? A wide destination cannot restore discarded high bits. Why is the final int conversion safe? Under the promised contract the leftover lies in 0..n. Why not use this to validate received data? Different invalid multisets can share a total.

Why is this constant space in Java but logarithmic bits in a theoretical streaming model? One fixed-width long is one Java word; an unbounded mathematical number requires a growing bit representation. State the model and avoid mixing its measures. Why prefer a read-only checksum over placement when both are linear? Mutation permission and explanation fit matter in addition to asymptotic runtime.

[Missing Numbers](../04-arrays/notes/09-missing-numbers.md) | [Comparison](../comparisons/missing-domain-checksums-vs-placement.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
