# Subarray XOR Equals K

[Hashing](../README.md) | [Repository](../../README.md) | Coverage

![Diagram: Subarray XOR Equals K](../diagrams/09-subarray-xor-equals-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Earlier boundary XOR is 4<br/>It occurred twice"] --> B["New boundary XOR is 2<br/>Target is 6"]
 B --> C["Needed key is 2 XOR 6<br/>That key is 4"]
 C --> D["Add both earlier boundaries<br/>Two nonempty ranges end here"]
 D --> E["Record the new prefix 2<br/>Only after counting"]
```

</details>

I want the number of nonempty contiguous ranges whose combined XOR is exactly the target. Equal values at different positions still create different ranges. The target is one bit pattern, not a numeric sum. This is Atlas source row 08.09 on page 6, mapped to Prefix XOR + HashMap.

For `[4,2,2,6,4]` and target 6, the answer is four. The ranges are `[0,2)`, `[1,4)`, `[3,4)` and `[0,5)`. I use half-open boundaries throughout: `[start,end)` includes start and stops before end. This keeps the empty prefix at boundary zero rather than inventing an array element at index -1.

Read [HashMap basics](01-hashmap-basics.md), [prefix-sum counting](07-subarray-sum-equals-k.md) and [longest sum](08-longest-subarray-with-sum-k.md) first. Their map payloads are not interchangeable. The later dedicated prefix-XOR chapter is a separate source row, not completed by this note.

## Start by extending each range

Fix a start. Set its running XOR to zero. Extend the end one element at a time and XOR that element into the running value. Increment the answer whenever it equals the target. Each nonempty range has exactly one start and one final element, so this visits every candidate once.

This is quadratic time because there are n(n+1)/2 ranges. It needs constant auxiliary state, and it is a useful independent baseline for small inputs. Recomputing each range from scratch would add a third loop and cubic work. A slow baseline should still avoid repeated work that is easy to remove.

The compiled `byExtendingStarts` method keeps the original input unchanged. Empty input returns zero. Null is rejected rather than silently treated as an empty sequence. Every signed int value and signed int target is valid, including the sign bit.

## Turn ranges into boundary pairs

Let `P[0]=0`. Define `P[t]` as the XOR of the first t elements. The prefix boundaries for the running example are `[0,4,6,4,2,6]`.

For `[start,end)`, the two prefixes share every element before start. XORing those prefixes cancels every shared bit twice. What remains is exactly the range:

```text
rangeXor(start,end) = P[end] XOR P[start]
P[end] XOR P[start] = target
P[start] = P[end] XOR target
```

The last step XORs both sides with `P[end]`. XOR is its own inverse. It is not subtraction. There is no numerical ordering requirement and no arithmetic carry. Negative words work under the same fixed-width bit identity.

A prefix array alone does not make counting linear. `byPrefixPairs` still tries every pair of boundaries with start strictly before end. It takes quadratic time and linear auxiliary space. Its purpose is to isolate the cancellation identity before replacing the search over earlier boundaries.

## Store how many earlier boundaries match

Before reading any element, store `{0:1}`. That one occurrence is the empty prefix at boundary zero. For each new right boundary, compute its prefix, look up the frequency of `prefix XOR target`, add the entire frequency, and only then record the current prefix.

The map stores frequencies, not presence and not earliest positions. Two earlier equal prefixes are two distinct starts. Keeping only one loses ranges. Keeping the earliest position answers a longest-range question, not this counting question.

The table labels End and Read mean the new end boundary and value read. XOR is the new prefix, Need is its required earlier key, and Hits is that key's earlier frequency.

| End | Read | XOR | Need | Hits | Total |
| --- | --- | --- | --- | --- | --- |
| 1 | 4 | 4 | 2 | 0 | 0 |
| 2 | 2 | 6 | 0 | 1 | 1 |
| 3 | 2 | 4 | 2 | 0 | 1 |
| 4 | 6 | 2 | 4 | 2 | 3 |
| 5 | 4 | 6 | 0 | 1 | 4 |

At boundary four, earlier prefix 4 occurred at boundaries one and three. Both starts work, so the answer grows by two. The map then records prefix 2 once for later right boundaries. It does not store the ranges themselves.

## Why the streaming order is correct

Before processing end boundary t, the map contains exactly the frequencies of `P[0]` through `P[t-1]`. Every earlier prefix equal to `P[t] XOR target` defines one valid nonempty range ending at t. Every valid range ending there has that matching earlier prefix. The lookup therefore counts all and only those ranges.

After counting, recording `P[t]` establishes the same invariant for the next boundary. Different right boundaries cannot count the same range twice. The seed handles ranges beginning at zero without a separate special-case branch.

If target is zero, recording first pairs the current prefix with itself and adds one empty range per element. On `[0]`, that broken version returns two instead of one. If I seed zero and also add a separate `prefix == target` branch, ranges starting at zero are counted twice. Use one coherent convention.

## Runnable Java

The complete class below is the compiled source. It keeps XOR state in int and counts in long. Widening every negative input to long would change the representation contract without helping the count.

```java
package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts nonempty contiguous ranges. Every int bit pattern and target is valid. */
public final class SubarrayXorCounts {
    private SubarrayXorCounts() {}

    public static long byExtendingStarts(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        long answer = 0;
        for (int start = 0; start < values.length; start++) {
            int range = 0;
            for (int end = start; end < values.length; end++) {
                range ^= values[end];
                if (range == target) answer++;
            }
        }
        return answer;
    }

    public static long byPrefixPairs(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int[] prefix = new int[Math.addExact(values.length, 1)];
        for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] ^ values[i];
        long answer = 0;
        for (int end = 1; end < prefix.length; end++) {
            for (int start = 0; start < end; start++) {
                if ((prefix[end] ^ prefix[start]) == target) answer++;
            }
        }
        return answer;
    }

    public static long byEarlierFrequencies(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Long> earlier = new HashMap<>();
        earlier.put(0, 1L);
        int prefix = 0;
        long answer = 0;
        for (int value : values) {
            prefix ^= value;
            // Query strictly earlier boundaries. Inserting first counts empties for target zero.
            answer += earlier.getOrDefault(prefix ^ target, 0L);
            earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1L);
        }
        return answer;
    }
}
```

Run `mvn -pl 08-hashing -am clean verify` from the repository root, then `java -cp 08-hashing/target/classes atlas.hashing.SubarrayXorCountsDemo`.

```text
XOR 6, extend starts: 4
XOR 6, prefix pairs: 4
XOR 6, earlier frequencies: 4
Three zero words, XOR 0: 6
Two negative words, XOR 0: 1
```

## Cost, limits and type choices

The streaming method makes one map lookup and one map update per element. With properly dispersed hashes, Java HashMap basic operations have constant-time performance, so the expected running time is linear. This is not an unconditional worst-case hash-table guarantee. At most n+1 distinct prefixes are retained, so auxiliary space is linear. A bounded parity state can use an array, but a 1024-cell table cannot represent arbitrary 32-bit XOR keys.

The result can exceed int even when all inputs are tiny. For 100000 zeros and target zero, every range matches, giving exactly 5000050000. A long return type does not repair a count already overflowed inside an int. The implementation uses long map frequencies too, including the seeded empty boundary. For any Java array length representable by int, n(n+1)/2 fits in long; each step only adds nonnegative counts up to that limit.

`byPrefixPairs` allocates an extra n+1 array and checks that length addition. The brute-force and streaming methods do not need that array. Allocation can still fail for huge inputs, as with other Java collections. No arbitrary small XOR-key bound is imposed on the general library.

## Recognition and failure conditions

The clues are a contiguous range, an exact XOR target, and a counting objective. The operation must let two prefix states recover the intervening range. XOR does. AND and OR lose information, so replacing XOR with either one breaks the cancellation equation.

Do not use a sum-style window based on whether the current value is above or below the target. Even with nonnegative values, extending XOR can make the number smaller or larger. On `[2,3]`, target 1, the first value 2 is above 1, but discarding it loses the valid full range because `2 XOR 3` is 1. Sorting destroys contiguity and is not a repair.

The objective decides the map value. Existence needs presence. Counting needs frequencies. Longest length needs earliest positions. Recovering every range needs stored start positions and can require quadratic output. These are separate contracts built on the same cancellation identity.

## Practice with increasing hints

Use the [practice route](../problem-sets/subarray-xor-practice.md) for current verified statements and separate explanations. Easy Decode XORed Array 1720 practises the inverse identity but is not a subarray-count problem. Medium Count the Number of Beautiful Subarrays 2588 turns removable bit pairs into XOR zero, then counts matching prefix frequencies. Hard Find Longest Awesome Substring 1542 uses ten-bit digit parities and earliest compatible boundaries, not frequencies. Its existing original solution is reused unchanged and its different objective is stated, rather than pretending it solves the same counting task.

For the central task, first write the range using two prefixes. Then isolate the earlier prefix. Finally decide what the payload must count. Try `[0,0]`, target zero, before trusting the update order.

## Edge cases and revision

An empty array has no nonempty ranges. A single element matches exactly when it equals the target. Repeated zeros produce many distinct ranges, not one. Negative values do not invalidate XOR cancellation. A target sign bit does not need absolute values or an unsigned conversion. Null is an error. None of the methods mutates the input.

Remember four details: boundary zero exists once, the lookup uses `prefix XOR target`, a match adds the whole earlier frequency, and the current prefix is recorded afterward. Prove those details rather than memorizing a map recipe.

## Interview questions with answers

**Why not a set?** A set merges equal prefix occurrences and loses distinct starts.

**Why not the earliest map from longest sum?** It remembers enough to maximize one length, but not how many starts share that value.

**Does signed input break the method?** No. Both operands are int words, and XOR cancellation is a bit identity. Numerical positivity is irrelevant.

**Can a prefix array answer a single supplied range quickly?** Yes, after linear preprocessing. Counting all target ranges still needs either pair enumeration or a frequency summary.

**Why is the answer long while the key remains int?** Keys describe 32-bit XOR states. The answer describes how many ranges exist, which is a different quantity.

Related reading: [prefix counting](07-subarray-sum-equals-k.md), [earliest-boundary objective](08-longest-subarray-with-sum-k.md), [HashMap contract](01-hashmap-basics.md) and [parent topic](../README.md).
