# Linear search: decide what a match means

[Searching algorithms](../README.md) · [Repository](../../README.md) · [Sequential Traversal](../../patterns/sequential-traversal-search.md)

A scan checks the next element because nothing about the unseen elements lets me skip them safely. In `[4, 7, 4, 2]`, searching for `4` can mean index `0`, index `2`, both indices `[0, 2]`, or a count of `2`. The comparison is the same. The stopping rule is not.

The PDF maps this row to **Sequential Traversal**. The [pattern guide](../../patterns/sequential-traversal-search.md) explains that mapping separately. This note teaches how to select the answer contract before choosing a loop. It does not complete later binary-search or boundary-search rows.

## Why a scan exists

For one query on unsorted data, a scan needs no copied array, sorted order or index structure. That makes it a useful first approach and a reference implementation for checking something faster. It is also the whole solution when reading every answer is required.

If an algorithm leaves one arbitrary position unread, an adversary can put the only target there. An absent answer therefore needs all `n` equality tests in the worst case when no information about the data is available. There is no general logarithmic improvement to this problem without adding a useful condition or preprocessing.

Read [loops](../../01-programming-fundamentals/notes/04-for-loops.md), [arrays](../../04-arrays/notes/01-array-traversal.md) and [complexity](../../02-time-and-space-complexity/README.md) first. An index is a position, not the value stored there. All indices here are zero based.

## Fix the result before fixing the loop

- **First index:** scan from the front and return immediately on equality. Absence is `-1`.
- **Last index:** scan from the back and return immediately on equality. This avoids visiting a long matching prefix just to remember its last match.
- **All indices:** scan from the front and append every matching position. Do not return at the first match.
- **Count:** scan every element and increment an integer, without storing positions.
- **Existence:** first-index search can answer it with `index >= 0`. It is allowed to stop early.

The input need not be sorted. Negative values, duplicates and the full `int` range are fine. Equality does not require subtracting values, so `Integer.MIN_VALUE` and `Integer.MAX_VALUE` do not introduce overflow.

![Diagram: Sequential search reasoning](../diagrams/01-linear-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["values = 4, 7, 4, 2; target = 2"] --> B["i = 0: compare 4; miss"]
 B --> C["i = 1: prefix 0 is rejected; compare 7"]
 C --> D["i = 2: prefix 0..1 rejected; compare 4"]
 D --> E["i = 3: prefix 0..2 rejected; compare 2"]
 E --> F["Match: first index 3; four equalities"]
 F --> G["Earlier positions already proved unequal"]
```

</details>

The diagram's exhausted prefix is a proof, not merely a picture of a pointer. At the start of iteration `i`, positions `[0, i)` have all failed the first-match test. If position `i` matches, there cannot be an earlier match. If the loop reaches `i == n`, every position has failed. Returning `-1` is then justified. The unread suffix gets shorter each iteration, which proves termination.

## Dry run with exact comparisons

For `[4, 7, 4, 2]`, target `4`, the first equality test is true. `inspectFirst` returns `FirstMatch[index=0, comparisons=1]`. For target `2`, the tests are `4==2`, `7==2`, `4==2`, `2==2`. It returns `(3, 4)`. For target `9`, all four tests fail and it returns `(-1, 4)`. An empty array returns `(-1, 0)`.

`comparisons` counts only tests of an array value against the target. It does not count loop bounds or the null check. The result record validates its own shape: a nonnegative first index must have exactly `index + 1` comparisons. It is an observation, not an input-size certificate. The public constructor cannot check whether a claimed missing result really inspected an unknown array.

For all indices of `4`, index `0` adds `0`, index `1` adds nothing, index `2` adds `2`, and index `3` adds nothing. The answer is `[0, 2]`. See the [worked trace](../../worked-examples/linear-search-prefix-and-stop.md) for the opposite-direction and nested-word cases.

## Runnable Java 17

[LinearSearch.java](../src/main/java/atlas/searching/LinearSearch.java) contains the generic implementations. [LinearSearchJudge.java](../src/main/java/atlas/searching/LinearSearchJudge.java) checks the narrower official practice domains. [The demo](../src/main/java/atlas/searching/LinearSearchDemo.java) prints four concrete results. JUnit exercises exhaustive small inputs, seeded rank checks, character membership, boundaries and output ownership.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Sequential scans over original positions, plus explicitly sorted-rank tasks. */
public final class LinearSearch {
    private LinearSearch() { }

    public record FirstMatch(int index, int comparisons) {
        public FirstMatch {
            if (index < -1 || comparisons < 0 || (index >= 0 && comparisons != index + 1))
                throw new IllegalArgumentException("invalid first-match observation");
        }
    }

    /** Comparisons count only equality tests against target. */
    public static FirstMatch inspectFirst(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) return new FirstMatch(i, i + 1);
        }
        return new FirstMatch(-1, values.length);
    }

    public static int firstIndex(int[] values, int target) {
        return inspectFirst(values, target).index();
    }

    public static int lastIndex(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = values.length - 1; i >= 0; i--) {
            if (values[i] == target) return i;
        }
        return -1;
    }

    public static List<Integer> allIndices(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) answer.add(i);
        }
        return List.copyOf(answer);
    }

    public static int count(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int answer = 0;
        for (int value : values) if (value == target) answer++;
        return answer;
    }

    /** Baseline for a different contract: positions AFTER sorting, not source indices. */
    public static List<Integer> sortedTargetIndicesBySorting(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        return allIndices(sorted, target);
    }

    /** Sorted equal values occupy the rank interval [less, less + equal). */
    public static List<Integer> sortedTargetIndicesByCounting(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        int less = 0, equal = 0;
        for (int value : values) {
            if (value < target) less++;
            else if (value == target) equal++;
        }
        List<Integer> answer = new ArrayList<>();
        for (int i = less; i < less + equal; i++) answer.add(i);
        return List.copyOf(answer);
    }

    /** Generic UTF-16-unit membership. Empty words and empty arrays are allowed. */
    public static List<Integer> wordsContaining(String[] words, char target) {
        Objects.requireNonNull(words, "words");
        for (String word : words) Objects.requireNonNull(word, "word");
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == target) {
                    answer.add(i);
                    break;
                }
            }
        }
        return List.copyOf(answer);
    }
}
```

The array methods do not mutate the input. Null arrays throw `NullPointerException`. Returned lists are immutable snapshots; there is no shared answer buffer between calls. Generic array methods accept empty arrays and any `int` values. `wordsContaining` accepts empty words and arrays, but rejects null words even if an earlier word already matches. It deliberately compares UTF-16 code units through `charAt`, not Unicode code points or visible characters. The official word practice uses lowercase English, so one `char` is sufficient there.

Run from the repository root:

```bash
mvn -pl 06-searching-algorithms -am test
java -cp 06-searching-algorithms/target/classes atlas.searching.LinearSearchDemo
```

Expected demo output:

```text
FirstMatch[index=0, comparisons=1]
[0, 2]
[1, 2]
[0, 1]
```

## An optimisation must preserve the question

Sorting first just to find one original index is usually the wrong improvement. Sorting changes positions, costs `O(n log n)` and can break the required result. Binary search requires sorted order and is a later row, not an interchangeable drop-in loop.

A different question can use a better summary. [Find Target Indices After Sorting Array](https://leetcode.com/problems/find-target-indices-after-sorting-array/) asks for positions in the sorted array. A copied sort followed by an equality scan is a clear baseline. Counting values smaller than the target and equal to it produces the same sorted positions without sorting. This is not returning the original positions faster. It is exploiting the sorted-rank contract. The [rank derivation](../../worked-examples/linear-search-sorted-ranks.md) proves it and includes both tested methods.

For many existence queries on fixed data, building a set can replace repeated full scans with expected constant-time lookups, at the cost of memory and preprocessing. A set does not preserve first indices or duplicate counts. Build a suitable map if those are needed. This batch does not implement that later hashing work. The [comparison guide](../../comparisons/linear-search-scan-sort-and-index.md) keeps those conditions separate.

## Complexity, with the contract attached

First and last search have best-case `Theta(1)` on a nonempty array when the first inspected element matches. If the match is the `k`th inspected item, the time is `Theta(k)`. Absence and the worst case are `Theta(n)`. Empty input takes constant overhead and zero target comparisons. Auxiliary space is `O(1)`.

All-indices and count always inspect `n` values, so their scan time is `Theta(n)` and total including fixed overhead is `Theta(n+1)`. All-indices has `O(k)` output for `k` matches. Its immutable conversion may briefly hold another `O(k)` reference array, so this implementation's transient auxiliary allocation is `O(k)` too, not a strict constant. Count uses `O(1)` auxiliary space and one integer output.

Copied sorting plus scan costs `O(n log n + n + k)` time and `O(n + k)` allocated space. Counting sorted ranks costs `Theta(n+k+1)` time. The counters need `O(1)` space, but constructing and freezing the `k`-item list allocates `O(k)` including temporary storage. Since `less + equal <= values.length`, the rank bound cannot overflow a legal Java array length.

For `w` words with total UTF-16 length `L`, membership takes `O(w+L)` time and `O(k)` output and temporary list storage. The validation loop reads all `w` references even if every membership test stops at the first character. No character is inspected twice by the inner scan in one word. A repeated character must not add the same word twice.

## Edges and mistakes to catch

The tests include empty and singleton arrays, absent targets, both integer extremes, all-equal large arrays, null arrays, immutable outputs and repeated calls. Sorting a clone preserves the caller. Returning `0` for absence confuses a valid first position with failure. Using `<= values.length` reads past the array. Ending an all-match loop on its first equality loses duplicates. Returning a target value instead of its index changes the answer type.

For nested membership, `break` leaves only the inner character loop. Returning from the method there would skip later words. In the generic method a surrogate half can match a `char` target; do not describe that as a full emoji match.

## Practice and interview checks

[Verified practice and separate original solutions](../../problem-sets/linear-search-practice.md) cover two free Easy problems: sorted target indices and word membership. No Medium or Hard problem is added just to fill a difficulty label. The scan itself does not meet a problem that explicitly requires logarithmic time.

Can I explain why an unsorted failed search must inspect every position? Why does reverse traversal return the last match without a saved index? What changes when the caller needs all matches? Which positions does sorting preserve? Why can a nested loop still be linear in total characters? Why is the immutable list's transient memory not constant?

For revision: name the answer, name what the already-read prefix proves, and stop only when that answer is settled. Check original positions versus sorted ranks before changing the input order.
