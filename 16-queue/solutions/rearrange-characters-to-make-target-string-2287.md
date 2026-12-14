[Queue](../README.md) | [Repository root](../../README.md)

# 2287. Rearrange Characters to Make Target String

## What the problem asks

Two strings are given: a source of letters and a target word. Letters may be taken from the source and rearranged, and the question is how many whole copies of the target can be built.

The official contract is at https://leetcode.com/problems/rearrange-characters-to-make-target-string/ and its examples answer `2`, `1` and `1`.

## Three hints, in order

- Order does not matter, because the letters are rearranged, so only counts matter.
- One copy of the target needs a fixed number of each of its letters, so each needed letter allows a whole number of copies.
- The scarcest needed letter decides the answer, so take the smallest share.

## The solution

```java
    public int rearrangeCharacters(String source, String target) {
        int[] have = new int[26];
        int[] need = new int[26];
        for (int i = 0; i < source.length(); i++) {
            have[source.charAt(i) - 'a']++;
        }
        for (int i = 0; i < target.length(); i++) {
            need[target.charAt(i) - 'a']++;
        }
        int best = Integer.MAX_VALUE;
        for (int slot = 0; slot < 26; slot++) {
            if (need[slot] == 0) {
                continue;
            }
            best = Math.min(best, have[slot] / need[slot]);
        }
        return best;
    }
```

Slots the target does not need are skipped, so a source letter that the target never uses cannot drag the answer down. The target is guaranteed to be non-empty, which is why the smallest share is always set.

## What it costs

- One pass over each string, so linear in their lengths.
- Two arrays of twenty-six counters, so constant space.
- No sorting, because a count of each letter is all a rearrangement needs.

## What the tests check

- All three official examples.
- A target letter missing from the source, which gives zero.
- An evenly divisible case and a target that repeats one letter, which is decided by that letter alone.


![Diagram: the smallest share](../diagrams/fn-solution-2287.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count source letters"]
 A --> B["Count target letters"]
 B --> C["Take the smallest share"]
```

</details>
