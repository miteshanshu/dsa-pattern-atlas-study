# Cyclic Sort, value-to-home placement

## Central idea and recognition

A bounded integer value can name its own array home. With values 1..n, home(v)=v-1. With values 0..n, home(v)=v for values below n, while n is a legal sentinel with no array position. This is a special use of domain information, not a general replacement for comparison sorting.

Look for a known short integer universe tied to array length, missing or repeated values and permission to rearrange input. The exact range and mutation permission are load-bearing. If values are arbitrary integers, an attempted nums[value-1] can leave the array. If caller order must survive, cloning costs linear storage and changes the space claim.

The source calls this Cyclic Sort. The implemented behavior is value-to-home placement. With repeated values the result is not necessarily globally sorted. The purpose is to put one representative of every present value into its home so missing homes can be reported. The name should not obscure the output contract.

## Preconditions and ownership

The complete template below accepts a possibly repeated array of values 1..n, checks null and the full range before writes, rearranges the caller's array and returns a fresh ascending list of all absent values. Empty input is an explicit course extension. Invalid ranges throw before mutation. The shared private checkRange helper belongs to the owning production class and must remain with the template.

The separate distinct 0..n variant has another home rule, a sentinel check and one returned value. Its duplicate collision guard is not full validation and can throw after earlier swaps. Do not import that exception contract into the repeated 1..n method, where duplicates are allowed and equal residents simply advance.

## Template implementation

```java
  public static List<Integer> findDisappearedNumbers(int[] nums) {
    checkRange(nums);
    int i = 0;
    while (i < nums.length) {
      int home = nums[i] - 1;
      if (nums[home] == nums[i]) {
        i++;
      } else {
        int value = nums[i];
        nums[i] = nums[home];
        nums[home] = value;
      }
    }
    List<Integer> missing = new ArrayList<>();
    for (i = 0; i < nums.length; i++) if (nums[i] != i + 1) missing.add(i + 1);
    return missing;
  }
```

This exact method belongs to [DisappearedNumbersPractice](../04-arrays/src/main/java/atlas/arrays/DisappearedNumbersPractice.java). Its complete class includes ArrayList/List/Objects imports and pre-write range validation. This excerpt is not a standalone judge file. Run `mvn -pl 04-arrays -am test` from the repository root.

## Invariant, progress and proof

A correct home i contains i+1. A successful swap occurs only when the current value's home does not already contain that value. Putting v there therefore fixes a new home. It cannot break a correct home at the cursor: a correct cursor would already equal its own home and would have advanced without swapping.

Correct homes remain correct. A later arrival of the same value sees its representative and advances. Every successful swap increases the number of correct homes, so there can be at most n such swaps. The cursor advances at most n times. The code may recheck one cursor many times, but it cannot do quadratic total placement work because those rechecks fix different homes.

When an occurrence is passed, its value has a home representative. Future swaps preserve every established representative. At termination every originally present value has its representative home. Swaps preserve the multiset, so a home cannot contain a value that never appeared. Thus home mismatch is equivalent to absence, and a final ascending scan returns exactly the missing candidates.

![Diagram: cyclic sort](diagrams/cyclic-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Known value-to-home mapping<br/>Validate range before writes"] --> B["At each cursor<br/>Equal resident: advance<br/>Different resident: swap, then recheck"]
 B --> C["A successful swap fixes one new home<br/>Correct homes remain correct"]
 C --> D["Charge swaps to newly fixed homes<br/>Charge advances to cursor positions"]
 D --> E["At most n of each<br/>Placement work is linear"]
 E --> F["Final mismatch at home i<br/>Expected i+1 never occurred"]
```

</details>

[Editable diagram source](diagrams/cyclic-sort.mmd).

## Worked example and dry run

For [2,2,1], n=3. Cursor zero holds two and home one already holds two. Advance. Cursor one also holds two at its own home. Advance. Cursor two holds one, whose home zero holds two. Swap to [1,2,2]. Recheck cursor two: two is already represented at home one. Advance. Only home two mismatches expected three, so return [3].

That example also shows why a sorted-prefix invariant is too strong. Advancing past the first extra two did not mean index zero was final; it later received one. The real invariant concerns permanent correct homes and representation, not an immutable prefix of cursor positions. The output array may retain extras at missing homes.

For distinct [3,0,1] over 0..3, skip sentinel three at index zero. Place zero from index one into home zero, giving [0,3,1]. Then place one from index two into home one, giving [0,1,3]. The first mismatch is index two, the absent value. This uses a different mapping from the one-based template.

## Complexity and failure conditions

Placement plus validation and reporting takes O(n+1) time. Own working state is constant. A returned list of k missing values costs O(k+1) output storage, including references and boxed values. The official 448 follow-up excludes this returned list from auxiliary space; it does not claim zero allocation. Copying input adds O(n+1) auxiliary storage.

Missing the equal-resident guard can cause endless identical swaps. Advancing immediately after swapping can skip the incoming value. Using v-1 on the zero-based domain can read a negative home for zero. Using v on the one-based domain can read index n for the maximum value. Ignoring sentinel n in the zero-based variant can also read past the array.

This is not rotation's cyclic replacement. Rotation uses a permutation of positions fixed by a rotation distance; the payload values need not be bounded. It is not Floyd cycle detection either. Floyd follows a function under another domain/output/mutation contract. A shared cycle word is not a proof or a selection rule.

## Variants and practice

The distinct 0..n variant returns one mismatch or n after no mismatch. The repeated 1..n variant returns all mismatched homes plus one. A read-only presence array is simpler when mutation is forbidden and linear storage is acceptable. XOR/long sum fit a trusted single-gap distinct domain without reordering. Arbitrary sparse universes require another membership representation rather than unchecked direct addressing.

[Missing Number](../problem-sets/missing-number.md) checks the sentinel/one-gap variant. [Find All Numbers Disappeared in an Array](../problem-sets/find-all-numbers-disappeared-in-an-array.md) checks repeated residents and all gaps. Both official identities/contracts were verified; local adaptations are not online accepted submissions. Later Duplicate Numbers and First Missing Positive are not completed by naming them here.

Why is the loop linear? Charge successful swaps to newly fixed homes and advances to cursor positions. Why can an earlier cursor location change later? A represented duplicate need not already sit at its own expected index. Why is the final mismatch reliable? Every present value has a permanent representative, and swaps introduce no new values.

[Missing Numbers](../04-arrays/notes/09-missing-numbers.md) | [Comparison](../comparisons/missing-domain-checksums-vs-placement.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
