# Stack Matching

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/03-balanced-parentheses.md) | [Root](../README.md)

## Central idea and why it works

A string of brackets is balanced when every closer has a partner that opened before it and the pairs nest. The structure that decides this is a stack of the openers that have not been closed yet, because the only opener a closer is allowed to take is the most recent one still open, which is exactly the top.

The rule is worth stating as a rule rather than as a habit, because it is what separates matching from counting. Counting openers against closers answers the question for one bracket type and gives the wrong answer for several, since a string can have the right numbers and the wrong order.

![Diagram: Openers wait on a stack](diagrams/stack-matching.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Openers wait on a stack"]
 A --> B["A closer takes the top"]
 B --> C["The top is the newest opener"]
 C --> D["Empty at the end means balanced"]
```

</details>

## Recognition and preconditions

Use this when the question is about pairs that nest and every closer has one kind of partner: brackets, tags, blocks, or the openers and closers of an expression.

- The partner of a closer has to be the most recent unmatched opener, which is what makes a stack the structure and a count not enough.
- The empty case has to be checked before the top is read, or a closer with nothing open reads a slot that was never written.
- The end of the pass has to be checked as well, because a string can be fine at every character and still leave openers behind.
- If the pairs or the depth are needed, the stack has to hold indices rather than characters.

## Template implementation

The template is the matching pass from this chapter: a stack of indices, an empty check before the top is read, and a verdict that says which of the three failures happened.

```java
    public static MatchResult match(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        List<int[]> pairs = new ArrayList<>();
        int pushes = 0;
        int pops = 0;
        int maxDepth = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (BracketTable.isOpener(c)) {
                open.push(i);
                pushes++;
                maxDepth = Math.max(maxDepth, open.size());
            } else if (BracketTable.isCloser(c)) {
                if (open.isEmpty()) {
                    return new MatchResult(MatchResult.CLOSER_FIRST, i, c, 0, maxDepth, pushes, pops, toArray(pairs));
                }
                char top = s.charAt(open.peek());
                if (!BracketTable.matches(top, c)) {
                    return new MatchResult(MatchResult.WRONG_TYPE, i, c, open.size(), maxDepth, pushes, pops, toArray(pairs));
                }
                pairs.add(new int[] {open.pop(), i});
                pops++;
            }
        }
        if (!open.isEmpty()) {
            return new MatchResult(MatchResult.OPENERS_LEFT, s.length(), ' ', open.size(), maxDepth, pushes, pops, toArray(pairs));
        }
        return new MatchResult(MatchResult.BALANCED, s.length(), ' ', 0, maxDepth, pushes, pops, toArray(pairs));
    }
```

## Complexity and when to choose it

One read per character, one push per opener and one pop per closer, so the time is the length of the string and the space is the deepest nesting. Both are as small as they can be for a pass that has to look at every character.

Choose matching when the question is whether pairs nest and which partner belongs to which. Choose a counter when there is one bracket type and only a yes or no is wanted, and a second stack when a marker can play more than one role.

## Where it goes wrong

- Counting openers and closers instead of matching them, which accepts a string with the right numbers and the wrong order.
- Reading the top before checking that the stack is not empty, which fails on a closer with nothing open.
- Popping on a mismatch, which throws away an opener the string still needed and hides the count of what is left.
- Forgetting the check at the end, which accepts a string that leaves openers behind.
- Keeping characters when the pairs are needed, which loses the positions the nesting is made of.
- Treating a wildcard as if it had one role, which is the case that needs a second stack or a range of depths.
