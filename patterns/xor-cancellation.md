# XOR, cancel matched contributions

## Central idea

Exclusive OR compares corresponding bits. Equal bits give zero and different bits give one. Therefore x XOR x=0 and x XOR 0=x. Associativity and commutativity let equal values cancel even when their occurrences are separated in the input. The useful information is parity of occurrence, not order or arithmetic magnitude.

For one missing distinct value from 0..n, XOR the complete expected universe with the actual array. Every present value contributes once from each collection and cancels. The missing value contributes only from the universe and survives. XORing only received values omits the expected-domain half and is generally wrong.

## Recognition and preconditions

Use this when the problem specifies exact multiplicities that leave a known unmatched contribution. Here n input values are distinct members of 0..n. The universe has n+1 members, so exactly one is absent. Input can be read-only. Fixed-width bit operations avoid arithmetic-total overflow, but do not magically infer the universe or validate multiplicities.

The template checks null and range. It does not check uniqueness, which remains an explicit caller precondition. The separate checkedMissingNumber wrapper allocates presence storage when that promise is unknown. Do not hide that validation memory behind a constant-space claim.

Repeated 1..n input asking for every missing value is not this contract. Different absent/repeated sets can have equal XOR. A zero residue does not prove no values are missing. A plausible in-range residue does not prove valid input. This is algebra under a stated model, not a universal checksum authentication method.

## Template implementation

```java
  public static int missingNumber(int[] nums) {
    checkRange(nums);
    int residue = nums.length;
    for (int i = 0; i < nums.length; i++) residue ^= i ^ nums[i];
    return residue;
  }
```

The method comes from [MissingNumberPractice](../04-arrays/src/main/java/atlas/arrays/MissingNumberPractice.java). Keep the owning class and private checkRange helper. The range check is a read-only linear pass, followed by the XOR pass. No set or copy is allocated in this alternative.

## Invariant and proof

Before iteration i, residue equals n XOR the indices 0..i-1 XOR the actual prefix nums[0..i). It holds initially because both prefixes are empty. XORing i and nums[i] extends both prefixes by one contribution. The loop moves i forward and stops at n.

At termination the indices provide 0..n-1 and the seed provides n. Thus the expected universe has contributed once. Every actual value has also contributed once. Under the distinct-range promise, each present value occurs exactly twice in this combined multiset. Its bits cancel. The sole absent value occurs once and remains as the answer. This proof establishes both value correctness and why starting with n matters.

![Diagram: xor cancellation](diagrams/xor-cancellation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Expected 0,1,2,3<br/>Actual 3,0,1"] --> B["Combine contributions<br/>0,1,2,3,3,0,1"]
 B --> C["Reorder algebraically<br/>0 XOR 0, 1 XOR 1, 3 XOR 3, 2"]
 C --> D["Matched pairs become zero<br/>Unmatched expected 2 remains"]
 D --> E["The program need not reorder input<br/>Its accumulator uses the same identity"]
```

</details>

[Editable diagram source](diagrams/xor-cancellation.mmd).

## Detailed dry run

With nums=[3,0,1], seed residue=3. At i=0, update 3 XOR 0 XOR 3=0. At i=1, update 0 XOR 1 XOR 0=1. At i=2, update 1 XOR 2 XOR 1=2. The default return is two. The accumulator need not stay equal to the eventual missing value during the loop; it represents the combined processed prefixes.

With [0,1], seed two. At i=0, XORing zero twice leaves two. At i=1, XORing one twice also leaves two. The absent endpoint n survives even though it never appears as an array index. With [1], seed one and fold 0 XOR 1 to obtain zero, the missing lower endpoint. Empty input is a course extension with seed zero and no iterations.

## Complexity and storage model

Range validation plus n updates takes O(n+1) time. One accumulator, index and reference need constant own storage. Input stays unchanged. For Java int values this is a fixed-width machine-word analysis. A theoretical model that lets n grow without fixed word width counts O(log n) bits to store a domain value; calling one Java int constant space does not contradict that model.

XOR is not addition, so there is no growing arithmetic total to overflow. That does not make every surrounding operation safe: computing an invalid array index or a wrong length formula can still fail. The template's bounds and universe convention remain necessary.

## Failure cases and alternatives

Invalid [0,0] has n=2 and gives residue 3. It illustrates that range alone is not the distinct contract. Merely checking whether the output lies in 0..n cannot prove input valid either. Full validation should record distinct membership or use a separately proved validation method and count its costs.

Using ^ as exponentiation is a Java mistake. The operator is bitwise exclusive OR on these ints. Forgetting the seed n removes one expected contribution. XORing a one-based domain with a zero-based seed convention changes the algebra. Cancellation requires exact occurrence parity; it does not tolerate arbitrary repeated values simply because repeated pairs sometimes cancel.

Sum is another read-only linear summary for one gap. It is often easier to explain as missing contribution, but exact long arithmetic must be established before multiplication. Cyclic placement is another linear alternative when mutation is allowed and values name legal homes. Presence storage supports many gaps with repeats while keeping input unchanged, at linear auxiliary cost.

Two missing values can sometimes be separated using a distinguishing bit after computing their combined XOR, but that is a different algorithm with its own domain proof. This guide does not implement or count it. It also does not complete later source rows merely by mentioning related bit tricks.

## Practice and revision

[Missing Number](../problem-sets/missing-number.md) is the verified Easy exercise for this exact distinct 0..n contract. [Find All Numbers Disappeared in an Array](../problem-sets/find-all-numbers-disappeared-in-an-array.md) is the contrast where repeated multiplicities make a one-residue answer insufficient. Full independently written solutions and local judge examples live on their separate pages.

Why can terms be reordered in the proof without sorting the array? XOR is associative and commutative per bit, so expression order does not affect its final bit pattern. Why is the universe required? Received values alone do not tell you which absent candidate was expected. Why is uniqueness a precondition? Every present expected value must have exactly one actual mate for this cancellation argument.

[Missing Numbers](../04-arrays/notes/09-missing-numbers.md) | [Comparison](../comparisons/missing-domain-checksums-vs-placement.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
