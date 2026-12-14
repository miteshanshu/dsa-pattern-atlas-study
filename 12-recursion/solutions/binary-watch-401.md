# Solution: Binary Watch (401)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 401](../diagrams/generate-subsequences-solution-401.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["10 LEDs: 4 for hours, 6 for minutes"] --> B
 B["A call decides one LED"] --> C
 C["More LEDs on than asked: stop"] --> D
 D["All decided, none left: check"] --> E
 E["Hour at most 11, minute at most 59"]
```

</details>

## Problem and contract

[Problem 401](https://leetcode.com/problems/binary-watch/) describes a watch with 4 LEDs for the hour (0 to 11) and 6 LEDs for the minute (0 to 59). Given `turnedOn`, the number of LEDs that are on, return every time it could show, in any order. The hour has no leading zero and the minute has two digits. Official examples: `turnedOn = 1` gives the ten times `0:01`, `0:02`, `0:04`, `0:08`, `0:16`, `0:32`, `1:00`, `2:00`, `4:00` and `8:00`, and `turnedOn = 9` gives an empty list. Official constraint: `0 <= turnedOn <= 10`.

## Approach

The 10 LEDs are positions with the values 8, 4, 2, 1 for hours and 32, 16, 8, 4, 2, 1 for minutes. A call decides one LED, and it either turns it on, which adds its value to the hour or the minute and uses one of the LEDs left, or leaves it off. A call with a negative number of LEDs left stops. After the 10th LED, the call keeps the time only when no LEDs are left to use, the hour is at most 11 and the minute is at most 59. The hour is written with no leading zero, and the minute with a leading zero when it is below 10. The class returns the times in the order of the calls, and the statement accepts any order. This is the weakest fit of the three problems, since a loop over the 720 clock times is shorter.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: the watch has 10 LEDs worth 8, 4, 2 and 1 hours and 32, 16, 8, 4, 2 and 1 minutes. One call decides one LED, either picks it or leaves it off, and a call that has picked more LEDs than asked stops. When all 10 LEDs are decided with exactly the asked number on, an hour up to 11 and a minute up to 59 make a time. */
public final class BinaryWatch {
    private static final int[] VALUES = {8, 4, 2, 1, 32, 16, 8, 4, 2, 1};

    public List<String> readBinaryWatch(int turnedOn) {
        List<String> times = new ArrayList<>();
        decide(0, turnedOn, 0, 0, times);
        return times;
    }

    private void decide(int led, int left, int hour, int minute, List<String> times) {
        if (left < 0) return;
        if (led == VALUES.length) {
            if (left == 0 && hour <= 11 && minute <= 59) times.add(hour + ":" + (minute < 10 ? "0" : "") + minute);
            return;
        }
        if (led < 4) {
            decide(led + 1, left - 1, hour + VALUES[led], minute, times);
            decide(led + 1, left, hour, minute, times);
        } else {
            decide(led + 1, left - 1, hour, minute + VALUES[led], times);
            decide(led + 1, left, hour, minute, times);
        }
    }
}
```

## Complexity

Time O(2^10), at most 2047 calls, and space O(10) for the calls.

## What was tested

The official examples above, `turnedOn = 0`, and every `turnedOn` from 0 to 10 against a loop over the 12 hours and 60 minutes with the bit counts, in the module tests, plus 10000 cases of every `turnedOn` from 0 to 11 in a separate harness (seed 1048) that covers all three problems and compares as sorted lists. The clock loop is a different method from the recursion.

## Mistakes to avoid

- Writing the minute without a leading zero.
- Writing the hour with a leading zero.
- Forgetting that an hour of 12 or more, or a minute of 60 or more, is not a time.
- Comparing the list in a fixed order when any order is allowed.
