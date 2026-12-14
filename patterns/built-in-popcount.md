[Patterns](../README.md) | [Repository root](../README.md)

# Built-in Popcount

## Central idea and why it works

Every machine this code runs on already counts the ones in a word, and the count costs one instruction. Writing the loop by hand is how the count is learned, and calling the instruction is how the count is used: the loop says what the number means, and the instruction says what the machine can do with it in one step.

The rules:

- Use the built-in count in code that ships, because it is one instruction and the loop is not.
- Keep the hand-written count in the teaching and in the tests, because it is what the built-in count is checked against.
- Expect the same answer from both, on every value.
- Refuse a negative value in the hand-written counts, and know that the built-in count answers the word's width for one.

## Complexity and when to choose it

One instruction whatever the value, so the cost does not depend on how many ones there are or how high they sit. The hand-written loop is at most thirty-one steps, so the saving is real but small; the reason to use the instruction is that it is clearer at the call site and cannot be got wrong.

## Template implementation

The row's call, which replaces the loop with one instruction.

```java
        check(value);
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int count = Integer.bitCount(value);
        stats.recordOnes(count);
        return count;
    }
```

## Where it goes wrong

- Calling the built-in count on a negative value and expecting the hand-written count's answer, which the hand-written count refuses instead.
- Reporting steps for a count that has no loop, so the counters say something that did not happen.
- Using the built-in count in the teaching before the loop is understood, which hides the trick the chapter is about.
- Assuming the built-in count is constant time on every machine, when some old machines implement it as a loop.

![Diagram: one instruction, the count it returns](diagrams/built-in-popcount.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value"]
 A --> B["One instruction"]
 B --> C["The count it returns"]
 C --> D["No loop at all"]
```

</details>
