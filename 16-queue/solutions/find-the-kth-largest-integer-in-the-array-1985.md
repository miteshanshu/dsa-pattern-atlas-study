[Queue](../README.md) | [Repository root](../../README.md)

# 1985. Find the Kth Largest Integer in the Array

## What the problem asks

An array of digit strings stands for numbers that may be longer than any machine integer, and the question is the kth largest of them as a string, counting duplicates separately.

The official contract is at https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/ and its examples answer `3`, `2` and `0`.

## Three hints, in order

- Compare two numbers as strings: the longer one is larger, and equal lengths compare as text.
- Keep a heap of at most `k` numbers, and compare each new number with the smallest one held.
- Replace the smallest when the new number is larger, and answer the smallest when every number has been read.

## The solution

```java
    public static String kthLargestNumber(String[] nums, int k) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("the array holds at least one number");
        }
        if (k < 1 || k > nums.length) {
            throw new IllegalArgumentException("k counts a number that is there");
        }
        for (String number : nums) {
            if (number == null || number.isEmpty()) {
                throw new IllegalArgumentException("a number is at least one digit");
            }
            for (int i = 0; i < number.length(); i++) {
                if (number.charAt(i) < '0' || number.charAt(i) > '9') {
                    throw new IllegalArgumentException("a number is digits only");
                }
            }
        }
        String[] heap = new String[k];
        int size = 0;
        for (String number : nums) {
            if (size < k) {
                heap[size] = number;
                siftUp(heap, size);
                size++;
            } else if (bigger(number, heap[0])) {
                heap[0] = number;
                siftDown(heap, size, 0);
            }
        }
        return heap[0];
    }
```

The heap holds the `k` largest numbers seen so far and nothing else, so its root is the answer once the array is read. The comparison is the whole trick: length first, then text, which is what lets a hundred-digit number be compared without ever being converted.

## What it costs

- One pass over the numbers, and a logarithm of `k` per number for the sift.
- One array of `k` entries, whatever the length of the numbers.
- No conversion to an integer, and no sort of the whole array.

## What the tests check

- All three official examples, which answer 3, 2 and 0.
- The largest of four numbers, which answers 10, and a nineteen-digit number, which answers the nineteen-digit value.
- An empty array, a k of zero, a k past the end, an empty string, a letter and a null entry, all refused.
- The agreement with sorting every number on three hundred random arrays.

![Diagram: keep k, replace the smallest, read the root](../diagrams/kw-solution-1985.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep k numbers"]
 A --> B["Replace the smallest"]
 B --> C["The root is the answer"]
```

</details>
