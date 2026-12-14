[Stack](../README.md) | [Repository root](../../README.md)

# Decode String

## The row and what it asks

The fifteenth row simulated a process over objects in a row. This row parses a small language instead: a string where a count before a bracket repeats whatever the bracket holds, brackets nest, and the rest is literal text. The question is the string the encoding stands for.

The row's mapped technique is Stack-Based Parsing, and that label had no guide before this row, so this row creates [Stack-Based Parsing](../../patterns/stack-based-parsing.md) with its own diagram.

## Why parsing wants a stack

Reading left to right, the parser meets a count, then a bracket, then more input, and only when the bracket closes does the count apply. So the count and the part read so far both have to be held while the inside is read, and they have to come back in the reverse order they were saved: the innermost bracket closes first.

That is a stack, twice over. One stack holds the counts and one holds the parts, or one stack holds a pair of them, and a closing bracket pops both and appends the repeated inside to the part that was waiting.

## Why the digits are built, not read

A count can be more than one digit, so the parser cannot apply a count the moment it sees a digit. It keeps a running number, multiplying by ten and adding each new digit, and only when the bracket arrives does that number become a frame.

## Why the innermost bracket closes first

Brackets nest, so the most recently opened one is the first to close. A parser that tried to expand the outermost first would have to read the whole inside before it knew how many times to repeat it, which is why the stack's order is the order the language needs.

## What the row counts

- One read per character, which is the whole input.
- One push per opening bracket, because each one starts a frame.
- One pop per closing bracket, because each one ends a frame.
- The frames left waiting at the end, which is zero for a valid encoding.

## The lesson encoding

Nine characters: three, bracket, a, bracket, two, bracket, b, c, bracket.

- The three is built as a count, and the first bracket pushes a frame with that count and an empty part.
- The a is appended to the inside, and the closing bracket repeats it three times into the part that was waiting.
- The two and the second bracket push a second frame, the b and the c are appended, and the closing bracket repeats them twice.

The answer is a a a b c b c, in nine reads, two pushes and two pops, against ten reads for the route that rescans the string for the innermost bracket each time.

## What the answer has to keep true

- Both routes agree on the lesson and on two hundred random encodings.
- Plain text passes through untouched, and an empty string decodes to empty.
- A nested encoding repeats the inside first, so three of a two of c gives six c in the right places.
- The pushes equal the pops for every valid encoding.

## Where this goes next

The next rows evaluate expressions, where the stack holds operators rather than counts and the precedence decides when a pop happens. The practice problems here read a printed directory tree and a snippet of tags, and both parse left to right with the same frame idea.

![Diagram: A bracket opens a frame](../diagrams/16-decode-string.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A count comes before"]
 A --> B["A bracket opens a frame"]
 B --> C["A closing repeats it"]
 C --> D["The parts come back"]
```

</details>

