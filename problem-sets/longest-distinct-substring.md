# Longest distinct substring practice

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Medium practice

[LeetCode 3, Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) is currently Medium and free. The official statement, constraints, three examples and Java signature were checked on 24 November 2026. It asks for the length of a contiguous substring, not the substring itself. The current bound is at most 100000 positions, with English letters, digits, symbols and spaces.

No Easy or Hard problem is relabelled to fill a difficulty quota. This page teaches this exact contract. Other window objectives remain separate source work.

![Diagram: longest distinct practice](../05-strings/diagrams/longest-distinct-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Substring means contiguous] --> B[Repeated unit breaks validity]
 B --> C[Move left past its previous copy]
 C --> D[Never move left backwards]
 D --> E[Measure repaired range]
 E --> F[Keep largest length]
```

</details>

[Editable source](../05-strings/diagrams/longest-distinct-practice.mmd).

## Hints in increasing detail

First ask what repeated value makes a candidate invalid. An earlier equal value outside the current range is not a conflict.

Next ask how far the start must move. It must pass the earlier occurrence of the incoming value, but it must not undo a previous repair.

Finally keep the latest position of each unit in a map. After reading position right, set left to max(old left, previous position plus one) when a previous position exists. Measure right minus left plus one after repair.

## Original solution reasoning

For each right endpoint, left is the earliest start that excludes all repeated pairs seen so far. The incoming value contributes one new constraint, after its previous occurrence. Taking a maximum keeps all earlier constraints too. Therefore the repaired range is valid and longest at this endpoint. Checking every endpoint yields the longest length overall.

This uses expected O(n) time with HashMap and O(min(n,U)) auxiliary storage. It returns an int, so there is no substring-output allocation. The ordinary judge contract does not require null handling; the reusable library explicitly rejects null. Under this problem's stated English-letter/symbol input, UTF-16 units match the intended simple-character positions. The general library separately documents decoded code-point behavior.

## Compiled implementation and judge assembly

```java
    public static Range byLastSeen(String text) {
        Objects.requireNonNull(text, "text");
        Map<Character, Integer> last = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            Integer previous = last.put(text.charAt(right), right);
            // A repeat outside the live window must not move left backwards.
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
```

This exact library method returns offsets; the judge needs its length. The [standalone Solution.java](../05-strings/judge/longest-substring-without-repeating-characters/Solution.java) has no repository package or helper dependency. It is compiled independently before publication. The [compiled adapter](../05-strings/src/main/java/atlas/strings/UniqueWindowJudge.java) delegates to the library's last-position method. Local example execution is not an online submission or an accepted-result claim.

## Official examples worked locally

`abcabcbb` returns 3. Once `abc` is found, later repeats force a repaired start and no longer answer appears. `bbbbb` returns 1 because every range of length two repeats b. `pwwkew` returns 3 through `wke` or `kew`; `pwke` is invalid because it skips a position. Empty input returns 0. `abba` returns 2 and tests the stale-position max rule.

## Common mistakes and follow-up

Measuring before repair can record an invalid range. Moving left backwards on a stale position can admit duplicates. Restarting the whole scan after a repeat throws away valid overlap. Using a set of the entire prefix confuses old occurrences with live ones. Sorting the string destroys contiguous positions.

Explain why a while loop in the [set version](../patterns/distinct-window-set.md) is amortized linear. Then explain why the [last-seen version](../patterns/last-seen-window-jump.md) must take a maximum. Compare their retained state in [the comparison](../comparisons/set-window-vs-last-seen.md), and follow [the abba trace](../worked-examples/unique-window-abba.md) without running the code first.
