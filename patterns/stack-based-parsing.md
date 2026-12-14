# Stack-Based Parsing

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/16-decode-string.md) | [Root](../README.md)

## Central idea and why it works

A parser reads its input once, left to right, and the state it must remember is whatever the rest of the input depends on. When the grammar nests, that state is a stack: a bracket or a tag opens a frame, everything read until it closes belongs to that frame, and closing it pops back to the frame that was waiting.

The reason the stack is the right shape is that the innermost bracket always closes first. The most recent thing opened is the first thing finished, so the last frame saved is the first one restored, and one pass with one stack covers a grammar of any depth.

What the frame holds is the grammar's business. In the decode row it holds a repeat count and the text read before the bracket. In the tag row it holds a name and whether the tag has seen content. In a path parser it holds only a running length. The pattern is the discipline of saving exactly what the frame needs and nothing else.

![Diagram: A frame per open bracket](diagrams/stack-based-parsing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The input is read in order"]
 A --> B["A bracket opens a frame"]
 B --> C["The frame holds the state"]
 C --> D["A closing pops it"]
 D --> E["The answer is assembled"]
```

</details>

## Complexity and when to choose it

One read per character, one push per opening and one pop per closing, so the time is the input length and the space is the nesting depth.

Choose it when the input is a string with brackets, tags or blocks and the answer depends on what is inside them. Choose a plain scan when nothing nests, a recursive descent when the grammar is large enough that the recursion documents it better, and a real parser generator when the grammar has alternatives and lookahead rather than plain nesting.

## Template implementation

The row's engine: one pass, one frame per open bracket, one pop per closing bracket.

```java
    public static DecodeResult stack(String s) {
        Deque<Integer> counts = new ArrayDeque<>();
        Deque<StringBuilder> parts = new ArrayDeque<>();
        StringBuilder cur = new StringBuilder();
        int repeat = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            reads++;
            if (c >= '0' && c <= '9') {
                repeat = repeat * 10 + (c - '0');
            } else if (c == '[') {
                counts.push(repeat);
                parts.push(cur);
                cur = new StringBuilder();
                repeat = 0;
                pushes++;
            } else if (c == ']') {
                int times = counts.pop();
                StringBuilder inner = cur;
                StringBuilder outer = parts.pop();
                for (int t = 0; t < times; t++) {
                    outer.append(inner);
                }
                cur = outer;
                pops++;
            } else {
                cur.append(c);
            }
        }
        return new DecodeResult(cur.toString(), reads, pushes, pops);
    }
```

## Where it goes wrong

- Applying a count before the bracket closes, when the inside is not read yet.
- Rebuilding the whole string for each innermost bracket, which is quadratic in the number of brackets.
- Resetting the count without saving it in the frame, which loses the outer repeat.
- Reading a bracket inside a quoted or CDATA block as structure, which starts a frame that never closes.
- Popping a frame without checking that one is open, which fails on an unmatched closing bracket.

