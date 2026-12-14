# Decode XORed Array, 1720

[Official problem](https://leetcode.com/problems/decode-xored-array/) | [Practice route](../problem-sets/subarray-xor-practice.md) | [Hashing](../README.md) | [Repository](../../README.md)

![Diagram: Decode XORed Array, 1720](../diagrams/xor-decode-1720.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First value is 1<br/>Encoded values are 1, 2, 3"] --> B["1 XOR 1 gives next value 0"]
 B --> C["0 XOR 2 gives next value 2"]
 C --> D["2 XOR 3 gives next value 1"]
 D --> E["Recovered values: 1, 0, 2, 1<br/>Adjacent XORs match the input"]
```

</details>

This Easy problem supplies the first original value and the XOR of every adjacent pair. I need to recover the original array, not count ranges. The useful link to prefix XOR is the inverse identity: a known operand cancels itself.

## Recover one neighbour, then repeat

For encoded[i] = original[i] XOR original[i+1], XOR both sides with original[i]. The two copies of original[i] cancel, leaving original[i+1]. Because first fixes original[0], every later value is uniquely determined. This is an induction, not a guess over possible arrays.

For encoded `[1,2,3]`, first 1, start with `[1]`. Next is 1 XOR 1 = 0. Then 0 XOR 2 = 2. Finally 2 XOR 3 = 1. The recovered array is `[1,0,2,1]`. Re-encoding its adjacent pairs produces exactly the supplied encoded array.

## Baseline and direct method

A deliberately slow baseline tries candidate next values in a bounded domain until the adjacent equation holds. The XOR inverse shows there is exactly one candidate, so enumerating it is unnecessary. A prefix array or hash table adds no information because each predecessor is already known. The direct recurrence visits each encoded value once.

## Ordinary Java judge class

```java
import java.util.Objects;

class Solution {
    public int[] decode(int[] encoded, int first) {
        Objects.requireNonNull(encoded, "encoded");
        if (first < 0) throw new IllegalArgumentException("first must be nonnegative");
        for (int value : encoded) {
            if (value < 0) throw new IllegalArgumentException("encoded values must be nonnegative");
        }
        int[] decoded = new int[Math.addExact(encoded.length, 1)];
        decoded[0] = first;
        for (int i = 0; i < encoded.length; i++) decoded[i + 1] = decoded[i] ^ encoded[i];
        return decoded;
    }
}
```

The class rejects null and negative values. Official encoded length is at least one; empty encoded is an explicit course extension returning the singleton first value. The code accepts the wider nonnegative int domain without imposing the official 100000 cap. It does not mutate encoded, and the result is newly allocated. The length addition is checked before allocation.

## Correctness and cost

Initially decoded[0] equals the required first. If decoded[i] equals the hidden original[i], the inverse equation makes decoded[i+1] equal the next original value. Induction recovers every position. Re-encoding is a useful independent postcondition.

Time is O(n), with one XOR per recovered neighbour. Auxiliary state excluding output is O(1). The required output occupies O(n) space. This is not a count, so no long answer is needed. Each XOR remains a nonnegative int for nonnegative int operands.

## Mistakes, hints and revision

Do not XOR an encoded value with the previous encoded value. The recurrence needs the previous decoded value. Do not claim an extra map makes it faster. Do not call the original first value an XOR prefix supplied by the problem; the hidden adjacent-pair contract is different.

First isolate one pair, then prove cancellation, then recover the example without code. Repeated encoded zero means equal neighbouring decoded values, which is valid. With first zero, the first recovered neighbour simply equals encoded[0].

The exact native class is packaged through an adapter for automated tests. Tests use actual examples and verify each independently re-encoded adjacent equation. No online acceptance is claimed. Compare the [main frequency count](../notes/09-subarray-xor-equals-k.md), where many possible earlier boundaries, rather than one known predecessor, require a map.
