# Count Pairs With Given Sum

I first decide what one pair means. Here it is two different positions i and j, with i < j, whose mathematical sum equals the target. Equal values at different positions still make different pairs. I need the total, not one witness and not a list of distinct values.

[Hashing](../README.md) | [Repository](../../README.md) | [Earlier Two Sum](05-two-sum.md)

![Diagram: 06 count pairs with given sum](../diagrams/06-count-pairs-with-given-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current value at later index j<br/>Need target minus value"] --> B["Read earlier complement frequency<br/>Each occurrence is a left-index choice"]
 B --> C["Add that full frequency<br/>No self-pair and no reverse copy"]
 C --> D["Record current value once<br/>Map now represents next prefix"]
```

</details>

This is source row 08.06 and its exact mapped technique, HashMap + Frequency Counting. It does not complete later hashing rows. Read [arrays](../../04-arrays/README.md), the earlier [frequency-counting note](03-frequency-counting.md) and [Two Sum](05-two-sum.md) first. The dedicated [prefix-multiplicity guide](../../patterns/pair-sum-prefix-frequencies.md) explains the mapped technique. The [contract comparison](../../comparisons/pair-count-output-contracts.md) separates similar-looking questions.

## One witness no longer holds enough information

For [2, 4, 2, 4, 4] and target 6, there are six pairs. The 2 at position 0 pairs with the three later 4s. The 2 at position 2 pairs with the two later 4s, and the earlier 4 at position 1. Storing one earlier index for value 2 loses one choice when another 4 arrives. Storing only membership loses the same information. I need the number of earlier occurrences.

The source problem is about index multiplicity. It does not ask for six output records, so the count can be found without materializing six pairs. With one hundred thousand zeros and target zero, the answer is 4,999,950,000. An int answer would wrap even though the input values are tiny. The library therefore returns long.

The public methods accept a nonnull int array and any int target. They compare mathematical sums, not wrapped int sums. Empty and singleton arrays return zero. Null is rejected with NullPointerException. No method changes the caller's array. The three methods return the same count, but use different state and costs.

## Start by enumerating the pairs

The direct method fixes the later position right and visits every earlier left position. This generates each unordered index pair once. It cannot pair a position with itself because left < right. It cannot repeat the reversed orientation because right is always the later position.

For each pair, cast one operand to long before adding. Casting a sum after int addition is too late. Two Integer.MIN_VALUE values have mathematical sum -4294967296, not zero. Without widening, the wrapped sum would create a false match for target zero.

There are n(n-1)/2 comparisons, so enumeration takes O(n^2) time and O(1) auxiliary space. Best and worst time are the same for a given n: this implementation visits every pair even when none match. This baseline is useful for small inputs and as an independent check. It becomes too slow when the array is large.

## Remove the repeated earlier scan

Before processing the current value x, let earlier[v] be the number of positions before it whose value is v. The partner value must be target - x. If earlier[partner] is c, the current position completes exactly c new pairs. Add c to the total, then increase earlier[x].

The order matters. Querying first excludes the current position. If x is exactly half the target, earlier[x] counts only earlier copies. Four copies of 3 with target 6 contribute 0, then 1, then 2, then 3. Their total is six. Inserting first would add one false self-pair at every position.

The loop invariant has two parts. Before position j, the map contains exactly the frequencies of positions below j. The total counts exactly the valid pairs whose later position is below j. Looking up the complement adds every valid pair ending at j, once for each earlier matching position. No other pair can end at j. Updating x then establishes the map invariant for j+1. Starting from an empty map and zero total is correct for the empty prefix. At termination every valid pair has one later position, so every valid pair has been charged exactly once.

This proof is why I do not divide the final answer by two. A full-array frequency method can count both orientations and need a correction. This prefix method never introduces the second orientation.

## Widening the complement and the result

The subtraction target - x is computed as long. With int operand s its true value is between -4294967295 and 4294967295. If that value lies outside the int range, no array element can equal it. The method skips the lookup rather than narrowing it to a different key.

The frequency stored for one value is at most n and fits int because an array length is an int. The total can be much larger. Even the conservative maximum length Integer.MAX_VALUE gives at most 2305843005992468481 unordered pairs, below Long.MAX_VALUE. This is a mathematical bound, not a claim that such an array can be allocated on a particular machine. The method still needs enough memory for its map.

A HashMap lookup or update is treated as expected constant time when hashes disperse properly. That gives expected O(n) time and O(u) auxiliary space, where u is the number of distinct input values. This is not a universal worst-case constant-time map guarantee. The implementation does not iterate the map, depend on its encounter order or preallocate an enormous capacity from a guessed distinct count. See the Java17 HashMap contract.

## Sorted duplicate runs are an alternative

A sorted copy gives another way to avoid the quadratic scan. Keep the smallest remaining value on the left and the largest on the right. If their sum is too small, the left value cannot form a valid pair with any remaining partner: even the largest is too small. Discard that left position. The symmetric argument discards the right position when the sum is too large.

When the sum matches and the endpoint values differ, count the full run at each endpoint. If their lengths are a and b, there are a&#42;b index pairs between the runs. Remove both runs. Every original index in one run can be paired with every original index in the other. Original positions need not be stored because the output is only a count, and sorting is a permutation of the same occurrences.

If both endpoint values are equal, every remaining value is equal. With m positions left, add m(m-1)/2 and stop. Multiplying two separately counted runs here would fail because they are the same run. The combination counts two distinct positions without orientation.

The sorted scan visits each position at most once. Sorting the protective copy costs O(n log n) time under the Java 17 int-sort implementation contract; the copy takes O(n) space. The scan itself needs O(1) state. Calling the whole unchanged-input method O(1) auxiliary space would hide the copy. These are alternative algorithms, not consecutive stages of the prefix method.

## Trace the information, not just the answer

For [2, 4, 2, 4, 4] and target 6, the first 2sees zero earlier 4s. The first 4sees one earlier 2. The next 2sees one earlier 4. Each of the last two 4s sees two earlier 2s. Contributions are 0, 1, 1, 2, 2, giving six. The [worked ledger](../worked-examples/pair-count-multiplicity-ledger.md) follows both algorithms and the actual demo output.

A useful counterexample is [3], target 6. There is a complement in value terms, but no second position. Another is [3, 3, 3, 3], target 6. There is only one distinct value pair but six index pairs. A maximum-disjoint-pairs question would return two instead. The output contract decides the state.

## Complete Java implementation

```java
package atlas.hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts unordered index pairs, not unique values or disjoint matches. */
public final class CountPairs {
    private CountPairs() {}

    public static long enumerate(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        long pairs = 0;
        for (int right = 0; right < values.length; right++) {
            for (int left = 0; left < right; left++) {
                if ((long) values[left] + values[right] == target) pairs++;
            }
        }
        return pairs;
    }

    /** Before recording this value, every map entry counts only earlier indices. */
    public static long prefixFrequencies(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> earlier = new HashMap<>();
        long pairs = 0;
        for (int value : values) {
            long needed = (long) target - value;
            if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
                pairs += earlier.getOrDefault((int) needed, 0);
            }
            earlier.put(value, earlier.getOrDefault(value, 0) + 1);
        }
        return pairs;
    }

    /** The protective copy keeps caller order unchanged. */
    public static long sortedRuns(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int[] sorted = Arrays.copyOf(values, values.length);
        Arrays.sort(sorted);
        int left = 0;
        int right = sorted.length - 1;
        long pairs = 0;
        while (left < right) {
            long sum = (long) sorted[left] + sorted[right];
            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else if (sorted[left] == sorted[right]) {
                long remaining = (long) right - left + 1;
                pairs += remaining * (remaining - 1) / 2;
                break;
            } else {
                int low = sorted[left];
                int high = sorted[right];
                long lowCount = 0;
                long highCount = 0;
                while (left <= right && sorted[left] == low) {
                    lowCount++;
                    left++;
                }
                while (left <= right && sorted[right] == high) {
                    highCount++;
                    right--;
                }
                pairs += lowCount * highCount;
            }
        }
        return pairs;
    }
}
```

## Recognition, limits and practice

A good signal for this pattern is an exact equality that determines a partner value, combined with a request to count all index pairs. The map stores multiplicity because many earlier positions may satisfy that equality. Negative values and zeros do not break the invariant. A changing target, a requirement to output every pair, deletion from a sliding window or a maximum set of disjoint pairs needs a different contract and extra reasoning.

The [practice route](../problem-sets/count-pairs-practice.md) includes Easy [Count Number of Pairs With Absolute Difference K](../solutions/difference-pairs-2006.md), Medium [4Sum II](../solutions/four-sum-count-454.md) and Hard [Triples with Bitwise AND Equal To Zero](../solutions/and-triples-982.md). They transfer multiplicity, not necessarily the source problem's index restrictions. In particular, the Hard problem uses ordered independently chosen indices and allows repeats. Current official statements, difficulty labels and Java starters were read. No online submission or acceptance is claimed.

## Checks and revision

Two complete clean Java 17 validations pass 1366 tests in 163 suites each, with no failures, errors or skips. Each full validation uses three bounded reactor selections covering every module once. New tests exhaust all small ternary arrays through length seven, compare full-int cases with BigInteger pair sums, check long-sized answers, null behavior and unchanged inputs. Three native classes separately pass 50000 independent checks. This is execution evidence, not registration or publication completion.

Explain why an index map is insufficient. Prove the query-before-update order. Give a case where int subtraction invents a partner. Derive a&#42;b and m(m-1)/2 from positions rather than memorizing formulas. State the copy's cost. Then explain which rule changes for the three practice problems.

Sources: HashMap API, [JLS integral arithmetic](https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html), Arrays API, [independent pair-count comparison](https://www.geeksforgeeks.org/dsa/count-pairs-with-given-sum/) and [community output-contract discussion](https://stackoverflow.com/questions/76600801/find-ordered-pairs-is-array-with-given-sum-but-array-has-duplicate-values). Implementations and explanations here are original. Some reference examples use int arithmetic or mutate input; the library contract above does neither.
