[Stack](../README.md) | [Repository root](../../README.md)

# 948 Bag of Tokens

## What the problem asks

A bag of tokens and a starting power, and the answer is the best score after playing any number of tokens, each face up for a score at the cost of its power or face down for its power at the cost of a score. The official statement is at https://leetcode.com/problems/bag-of-tokens/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Every face up move costs power and every face down move gains power, so the order of the tokens matters only through their sizes, which means sorting first.

</details>

<details>
<summary>Hint two</summary>

After sorting, the cheapest token is always the best one to spend face up, because it buys the same score for less power, and the dearest is always the best one to turn face down, because it returns the most power for the same score.

</details>

<details>
<summary>Hint three</summary>

So the only two moves worth making are at the two ends, and two pointers walking toward each other try them in the order the power allows, keeping the best score seen.

</details>

## The solution

Sort, then walk the two ends until they cross.

```java
    public static int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int left = 0;
        int right = tokens.length - 1;
        int score = 0;
        int best = 0;
        while (left <= right) {
            if (power >= tokens[left]) {
                power -= tokens[left];
                left++;
                score++;
                best = Math.max(best, score);
            } else if (score > 0) {
                power += tokens[right];
                right--;
                score--;
            } else {
                break;
            }
        }
        return best;
    }
```

The best score is kept as the pointers move, because a face down move lowers the score and the answer is the highest it ever reached.

## Complexity

One sort and one walk, so the time is the sort's and the walk is linear, with the array itself as space apart from the sort.

## Where it goes wrong

- Spending a dear token face up while a cheaper one is unplayed.
- Turning a cheap token face down while a dearer one is unplayed.
- Returning the score at the end of the walk instead of the best score seen.
- Turning tokens face down before any score exists, which the score check prevents.
- Playing a token twice, which the crossing pointers prevent.

![Diagram: Sort the tokens](../diagrams/tr-solution-948.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the tokens"]
 A --> B["Cheap end face up"]
 B --> C["Dear end face down"]
 C --> D["The best score stays"]
```

</details>

