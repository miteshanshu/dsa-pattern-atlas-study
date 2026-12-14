[Stack](../README.md) | [Repository root](../../README.md)

# 1111 Maximum Nesting Depth of Two Valid Parentheses Strings

## What the problem asks

A valid bracket string, and the answer is a labelling of every character into one of two subsequences, where both subsequences are valid bracket strings and the larger of their two depths is as small as possible. The official statement is at https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The depth of a bracket is the number of open brackets before it plus one, which is the size of the open stack at that moment.

</details>

<details>
<summary>Hint two</summary>

Send the brackets at odd depths to one side and the brackets at even depths to the other, and give a closing bracket the same side as its opener.

</details>

<details>
<summary>Hint three</summary>

That halves the peak, and no labelling can do better, because the two brackets at the deepest level are one inside the other and cannot both be at the same depth of the same side.

</details>

## The solution

One pass with the depth on the stack.

```java
    public static int[] maxDepthAfterSplit(String seq) {
        int[] answer = new int[seq.length()];
        Deque<Integer> open = new ArrayDeque<>();
        for (int i = 0; i < seq.length(); i++) {
            if (seq.charAt(i) == '(') {
                int depth = open.size() + 1;
                answer[i] = depth % 2;
                open.push(depth);
            } else {
                int depth = open.pop();
                answer[i] = depth % 2;
            }
        }
        return answer;
    }
```

The closing bracket takes the side of the opener it matches, because the opener's depth is popped from the stack, which is what keeps both subsequences balanced.

## Complexity

One pass over the string, so the time is its length and the space is the depth.

## Where it goes wrong

- Giving a closer a side that differs from its opener, which unbalances both subsequences.
- Using the index parity instead of the depth parity, which does not halve the peak on a nested string.
- Forgetting that the answer may be any valid labelling, which leads to rejecting a correct answer for not matching the sample output.
- Counting the depth after pushing the opener instead of before, which shifts every label by one.

![Diagram: Count the depth, split by parity](../diagrams/ev-solution-1111.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the depth"]
 A --> B["Split by parity"]
 B --> C["Each side halves it"]
```

</details>

