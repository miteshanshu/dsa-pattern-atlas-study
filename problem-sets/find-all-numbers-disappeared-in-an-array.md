# Find All Numbers Disappeared in an Array

[Official problem 448](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)

## The repeated-input contract

The verified official problem gives an array nums of n integers. Every value lies in 1..n. Return all values in that range that never occur. Repeats are legal, and several values can be absent. Public and internal IDs are 448, Easy and free. The actual Java entry returns List<Integer> from findDisappearedNumbers(int[] nums) in an ordinary Solution instance.

Official n equals nums.length and lies from 1 through 100000. Every nums[i] lies from 1 through n. The follow-up asks for O(n) time without extra space, allowing the returned list not to count as extra space. That exclusion does not make result storage physically disappear. The explanation counts a returned list of k boxed values separately from auxiliary working storage.

Our cyclic implementation returns a fresh ascending list and changes the input arrangement. Our scanning and boolean-presence alternatives leave input unchanged. Empty input returns an empty list as a labelled course extension. Invalid range values and null are rejected. Every range value is validated before a cyclic write, so a later bad value cannot leave an earlier partial rearrangement.

This is not the distinct 0..n problem. Repeated values contribute extra terms to sum or XOR. A single residual is no longer a list of absent candidates. The useful question is whether each possible home was represented, not whether every value was paired exactly once.

## Official examples

For [4,3,2,7,8,2,3,1], length is eight and the known universe is 1..8. Values 1,2,3,4,7,8 occur. Five and six never occur, so return [5,6]. The extra twos and threes do not create new universe members. Sorting could expose gaps, but the bounded values allow direct home addressing without a comparison sort.

For [1,1], length is two. The expected values are one and two. Return [2]. This short input is important for termination. A swap rule that repeatedly sends the second one to index zero without noticing that index zero already contains one would make no progress.

## Increasing hints

First hint. For every candidate 1..n, ask whether it occurs. A nested scan is a correct baseline. What information is being rediscovered for each candidate?

Second hint. A boolean array can record presence directly at index value-1. After marking every received value, scan all candidate indices and return the unmarked values. This uses linear extra working storage but does not need to modify input.

Third hint. If input is writable, its own positions can act as homes. Value v belongs at index v-1. Keep swapping an unsettled value into that home, but first check whether the destination already contains the same value. Equal residents mean this occurrence adds nothing and must not trigger an endless swap.

Fourth hint. After all placements, index i contains i+1 if that value occurred at all. A mismatch therefore means i+1 is absent. Prove that a successful swap fixes a new home, so the number of swaps is linear even though one cursor position may be processed repeatedly.

## Literal scanning and presence storage

The baseline checks every candidate separately. For candidate one, scan the array until one is found or the array ends. If absent, append one. Continue through n. At the start of each outer iteration, the output already contains exactly the absent smaller candidates in ascending order. A full failed inner scan proves absence of the next candidate. Appending only after failure preserves that invariant. The method returns a fresh list.

Worst-case time is quadratic because it may rescan much of the same array for many candidates. It uses constant own state besides the returned list. This baseline is useful for small-input verification and for seeing exactly what a faster presence representation must preserve.

The boolean alternative allocates n flags. For each value v, set seen[v-1]. Repeated writes of true do not change the meaning. After the marking pass, seen[i] is true exactly when i+1 occurred. Scan indices from zero upward and append every false position plus one. This is linear time with linear auxiliary flags plus result storage. Input order and content remain unchanged.

Presence flags and a checksum retain different information. A flag answers one candidate's membership question. A sum only answers an aggregate total. Several different absent/repeated combinations can produce the same aggregate. The extra memory buys the information required by the richer output contract.

## Cyclic placement, one home per value

The cyclic method also uses home v-1, but the input array stores each home's representative. At cursor i, compute home=nums[i]-1. The prior validation guarantees that home is a legal index. If nums[home]==nums[i], advance. The value either is already at its home or has another equal occurrence there. In both cases no new home would be fixed by swapping.

Otherwise save the current value, move the old home occupant to the cursor, and put the saved value into its home. Keep the same cursor. Its incoming value has not yet been checked. This is not a left-to-right sorting pass that guarantees every processed index equals its correct value; duplicate extra occurrences can remain at mismatched positions.

A successful swap puts v into home v-1 when that home was not already v. It cannot destroy a correct home at the cursor. If the cursor were correct, its current value would already name that same cursor as home and the equal-resident test would have advanced instead. A later attempt to place another v sees its existing representative and stops. Therefore every successful swap increases the number of correct homes. There are at most n correct homes, so at most n successful swaps. Cursor advances at most n times as well. A final scan is linear.

![Diagram: disappeared home invariant](diagrams/disappeared-home-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Range checked before all writes<br/>Current value v has home v-1"] --> B["If home already holds v, advance<br/>Otherwise swap v into its home<br/>and recheck the incoming value"]
 B --> C["Each successful swap fixes a new home<br/>No correct home is broken"]
 C --> D["At most n swaps and n advances<br/>Equal residents cannot loop forever"]
 D --> E["After placement finishes<br/>Mismatch at i means i+1 is absent"]
```

</details>

[Editable diagram source](diagrams/disappeared-home-invariant.mmd).

## Dry run with repeated values

Start [4,3,2,7,8,2,3,1]. Cursor zero holds four, whose home is index three. Swap to [7,3,2,4,8,2,3,1]. Home three is now fixed. Still at cursor zero, seven belongs at index six. Swap to [3,3,2,4,8,2,7,1]. Now place three at index two, obtaining [2,3,3,4,8,2,7,1]. Place two at index one, obtaining [3,2,3,4,8,2,7,1].

The cursor still holds three, but its home index two already holds three. Advance rather than swapping equal values. Indices one, two and three already hold their correct representatives. At index four, eight belongs at index seven. Swap to [3,2,3,4,1,2,7,8]. The incoming one belongs at index zero. Swap to [1,2,3,4,3,2,7,8]. The extra three at index four now sees its represented home and stops. The extra two at index five also stops. Seven and eight are already home.

The final array need not be sorted, and repeated extras are not deleted. Index four does not hold five, and index five does not hold six. Return [5,6]. Every present value has a representative at its home. The missing values are identified by missing representatives, not by reading the mismatched payloads as answers.

For [1,1], cursor zero is already home. Cursor one holds one, whose home already contains one. Advance. The final mismatch is index one, so append two. There is no swap and no special duplicate-removal phase.

![Diagram: disappeared duplicate stop](diagrams/disappeared-duplicate-stop.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 1,1<br/>Universe is 1,2"] --> B["i 0 holds 1 at home 0<br/>Advance"]
 B --> C["i 1 also holds 1<br/>Home 0 already contains 1"]
 C --> D["Equal-resident guard advances<br/>No endless equal-value swap"]
 D --> E["At index 1, resident is not 2<br/>Return fresh list containing 2"]
```

</details>

[Editable diagram source](diagrams/disappeared-duplicate-stop.mmd).

## Complete compiled Java

This exact formatted production class contains all three alternatives and the shared range check. The official entry is the cyclic method. Local ordinary-instance Solution adapters expose each selected method and pass both official examples. No online accepted submission is claimed.

```java
package atlas.arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** All absent values from 1..n; duplicates are valid. Returned lists are fresh and ascending. */
public final class DisappearedNumbersPractice {
  private DisappearedNumbersPractice() {}

  /** Read-only O(n squared + 1) time and O(1) auxiliary storage, excluding returned list. */
  public static List<Integer> byScanning(int[] nums) {
    checkRange(nums);
    List<Integer> missing = new ArrayList<>();
    for (int index = 0; index < nums.length; index++) {
      int candidate = index + 1;
      boolean found = false;
      for (int value : nums) {
        if (value == candidate) {
          found = true;
          break;
        }
      }
      if (!found) missing.add(candidate);
    }
    return missing;
  }

  /** Read-only O(n+1) time and O(n+1) auxiliary storage, plus returned list. */
  public static List<Integer> byPresence(int[] nums) {
    checkRange(nums);
    boolean[] seen = new boolean[nums.length];
    for (int value : nums) seen[value - 1] = true;
    List<Integer> missing = new ArrayList<>();
    for (int i = 0; i < nums.length; i++) if (!seen[i]) missing.add(i + 1);
    return missing;
  }

  /**
   * Reorders nums in place; O(n+1) time and O(1) auxiliary storage excluding returned list. Full
   * range validation precedes every write. Equal residents stop a duplicate swap.
   */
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

  private static void checkRange(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value < 1 || value > nums.length) throw new IllegalArgumentException("outside 1..n");
    }
  }
}
```

## Correctness and termination

Range validation makes every computed home legal before placement begins. Each successful swap fixes a new representative home without breaking another correct home. When the method advances from a cursor, that occurrence's value is represented at its home. That represented home is never broken later. When all cursors are processed, every value that occurred has a representative.

If value i+1 occurred, its home i must contain i+1, so the final scan never falsely labels it absent. If the home contains i+1, that value must have come from some original occurrence because swaps preserve the multiset. Thus a mismatched home corresponds exactly to an absent value. Scanning indices in order returns every absent value once and in ascending order.

There are at most n advances and at most n successful swaps. Equal residents advance rather than swapping, so repeats cannot create an infinite loop. The final scan terminates after n positions. This proof does not require all values to be distinct or occur at most twice; the official statement permits any multiplicity within the range.

## Complexity and ownership

Scanning takes O(n squared +1) worst-case time and O(1) auxiliary space, excluding its returned list. Presence marking takes O(n+1) time and O(n+1) auxiliary flags. Placement takes O(n+1) time and O(1) auxiliary scalar state while rearranging caller storage. All alternatives allocate a fresh list holding k missing values, with O(k+1) storage in the ordinary dynamic-array model. Integer boxing and list backing storage are real output costs.

The time bound for returned ArrayList appends is amortized. It does not promise every individual append has constant latency or that exactly k slots exist at every moment. No backing-capacity measurement is claimed. A clone-before-placement wrapper would preserve caller input but need O(n+1) additional storage, so it would not meet the constant-auxiliary follow-up under the same accounting.

## Edge cases, tests and mistakes

A complete permutation returns an empty fresh list. All-same input can return almost every candidate. Singleton [1] returns empty. Empty input is a course extension, not official input. Invalid zero, negative or larger-than-n values throw before mutation. Null is rejected rather than treated as an empty array. The returned list is independent of later input writes.

Tests exhaust all 50070 valid repeated domains through length six, comparing three alternatives with an independent candidate-search oracle. They verify input preservation for read-only methods, multiset preservation for cyclic placement and every originally present value at its home. Another 2000 seeded cases, official 100000 maximum, repeated-resident termination, fresh-list checks and invalid-before-write cases supplement them.

Do not use the zero-based home v here: value n would access index n. Do not append the resident at a mismatched index; append the expected value i+1. Do not assume a mismatched location is unprocessed; it can hold a legitimate extra occurrence whose home is already represented. Do not advance after a successful swap before checking the incoming value.

Single-missing XOR and sum are not substitutes for this membership proof. Repeated input changes both parity and totals. A sign-marking alternative is possible under another explicit mutation/restoration contract, but is not the implemented algorithm here. Naming it is not evidence that it was implemented or tested.

## Revision answers

Why does an equal resident stop swapping? Its value is already represented and swapping cannot increase correct homes. Why can extra duplicates remain in the final array? The output requires absent values, not a sorted or deduplicated array. Why are mismatched indices reliable? Each present value has a permanent home representative by the time all cursors are processed.

Why is the returned list excluded only from auxiliary space? The official follow-up explicitly allows that accounting; result memory still exists. Why validate every range first? A later invalid value should not leave earlier writes behind. Why not claim constant-space while cloning? The clone is additional working storage. Which source row is reviewed here? Only Missing Numbers; the later Duplicate Numbers row still requires its own complete treatment.

[Missing Numbers note](../04-arrays/notes/09-missing-numbers.md) | [Arrays chapter](../04-arrays/README.md) | [Repository root](../README.md)
