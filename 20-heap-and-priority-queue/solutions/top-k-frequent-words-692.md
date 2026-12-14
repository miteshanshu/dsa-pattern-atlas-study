[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 692. Top K Frequent Words

## The statement

Given a list of words and a number k, return the k words that appear most often, most frequent first, and alphabetically first when two words appear equally often.

## Hints

1. The counts are known before any ordering starts, so only the distinct words need ordering.
2. Only k words are wanted, so the heap does not have to be emptied.
3. Reading the top and replacing it with the last word of the heap is not the same as swapping it to the end, and the difference decides which way the order runs.

## The solution

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** LeetCode 692. Top K Frequent Words. */
public final class Q692 {

    private Q692() {
    }

    /**
     * The k words that appear most often, most frequent first, and alphabetically first when two
     * words appear equally often.
     *
     * <p>The counts are gathered once, then the distinct words are ranked in place by building a
     * max heap over them and taking the top k times. A word ranks above another when it appears more
     * often, or equally often and sorts earlier, so the top of the heap is the next word of the
     * answer and each take hands back one word without sorting every word. Unlike the in-place sort,
     * the taken word is read from the top and replaced by the last word of the shorter heap, so the
     * array is not reversed on the way out.</p>
     */
    public static List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> counts = new HashMap<>();
        for (String word : words) {
            counts.merge(word, 1, Integer::sum);
        }
        String[] distinct = counts.keySet().toArray(new String[0]);
        for (int i = distinct.length / 2 - 1; i >= 0; i--) {
            siftDown(distinct, i, distinct.length, counts);
        }
        List<String> answer = new ArrayList<>();
        for (int taken = 0; taken < k; taken++) {
            answer.add(distinct[0]);
            int end = distinct.length - 1 - taken;
            distinct[0] = distinct[end];
            siftDown(distinct, 0, end, counts);
        }
        return answer;
    }

    private static void siftDown(String[] words, int index, int size, Map<String, Integer> counts) {
        int i = index;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int largest = i;
            if (left < size && ranksAbove(words[left], words[largest], counts)) {
                largest = left;
            }
            if (right < size && ranksAbove(words[right], words[largest], counts)) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            String held = words[i];
            words[i] = words[largest];
            words[largest] = held;
            i = largest;
        }
    }

    private static boolean ranksAbove(String first, String second, Map<String, Integer> counts) {
        int firstCount = counts.get(first);
        int secondCount = counts.get(second);
        if (firstCount != secondCount) {
            return firstCount > secondCount;
        }
        return first.compareTo(second) < 0;
    }
}
```

## What it costs

One pass to count, one build over the distinct words, and k repairs, so the work is the count plus k times the logarithm of the number of distinct words.

## On the official examples

- The six words i, love, leetcode, i, love, coding with a k of two give i and love, because i comes before love alphabetically at the same count.
- The ten words the, day, is, sunny, the, the, the, sunny, is, is with a k of four give the, is, sunny, day.

## Why the top is read, not swapped

The in-place sort swaps the top to the back because the whole array has to be ordered. Here only k words are wanted, so the top word is read straight into the answer and the last word of the heap takes its place. That is why the heap ranks a frequent word as larger and a tie as alphabetically smaller: the top has to be the next word of the answer, not the last.

![Diagram: the top is read k times](../diagrams/hs-solution-692.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every word once] --> B[Build a heap of the distinct words]
  B --> C[Read the word at the top into the answer]
  C --> D[Move the last word of the heap to the top]
  D --> E[Repair over the shorter heap and repeat k times]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/heap-sort.md)
- [The values by count](sort-array-by-increasing-frequency-1636.md)
- [The row that teaches the sort](../notes/06-heap-sort.md)
