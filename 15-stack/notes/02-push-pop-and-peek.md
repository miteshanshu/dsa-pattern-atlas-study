[Stack](../README.md) | [Repository root](../../README.md)

# Push, Pop and Peek

## The row and what it asks

The row before this one built the stack. This row is about the three calls that use it, and about the one thing a stack guarantees: whatever was pushed last is what comes back first. The source maps the row to a single technique label, LIFO Operations, and that is the subject exactly.

The three calls are short enough to say in one breath. Push puts a value on the top. Pop takes the top value off and hands it back. Peek hands back the top value and changes nothing. A fourth call, size, is what every guard in this row is written against, because an empty stack has no top for a pop or a peek to read.

What makes the row worth a lesson is not the calls but what they refuse to do. There is no way to reach the second value from the top without popping the top first, no way to read the bottom without emptying the stack, and no way to sort what the stack holds. Those refusals are the reason the structure is useful, and the chapter uses them from the next row onward.

![Diagram: Three calls, one end](../diagrams/02-push-pop-and-peek.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three calls, one end"]
 A --> B["Push adds at the top"]
 B --> C["Pop returns and removes"]
 C --> D["Peek only looks"]
 D --> E["The last push leaves first"]
```

</details>

## What each call promises

- Push returns nothing. It adds one value at the top and changes the size by one, and it cannot fail except by running out of memory.
- Pop returns the value that was on the top and removes it. It changes the size by one, and on an empty stack it has nothing to return.
- Peek returns the value that is on the top and leaves the stack exactly as it was. Calling it twice in a row answers the same value twice.
- Size answers how many values are held, which is also how many pops the stack can serve before it is empty.

A peek that is followed by a pop is the ordinary way to look at a value and then decide. A pop whose value is thrown away is the ordinary way to remove the top without looking at it. Both appear in this row's practice problems.

## The order the calls create

A push and a pop are not inverses in the way addition and subtraction are, because the stack remembers the order. Push one, push two, push three, then pop three times answers three, two, one. Push one, pop, push two, pop answers one, two, which is the order the pushes happened in rather than the reverse.

That is the whole of the last in first out rule: the answer sequence depends on where the pops fall between the pushes, and the pop always takes the most recent push that has not been popped yet. Pushing one to five and then popping everything is the reverse of the pushes. Pushing and popping alternately is not.

The rule also says what a stack cannot produce. With four values pushed in the order one, two, three, four, the order three, one, two, four cannot be produced: three comes back only after one and two were pushed, and popping three leaves one and two underneath it, so one comes next and not two. Of the twenty four orders of four values, fourteen are reachable and ten are not.

## The lesson script

Twelve steps against a chain stack: push two, push seven, peek, push five, pop, peek, pop, pop, peek, push nine, pop, pop.

- Push two, push seven. The stack holds two, seven from the bottom to the top.
- Peek answers seven and changes nothing.
- Push five. The stack holds two, seven, five.
- Pop answers five, and the top is seven again.
- Peek answers seven.
- Pop answers seven, then pop answers two, and the stack is empty.
- Peek on the empty stack answers nothing at all, which the lesson records as none.
- Push nine, pop answers nine, and the last pop has nothing to answer.

The answers in order are seven, five, seven, seven, two, none, nine, none. Eight of the twelve steps answer something, and four of them are pushes that answer nothing.

## What the lesson costs

A write is one assignment to a link or to the head, and a read is one value taken from the head. The chain stack makes twelve writes and six reads over the twelve steps.

- The four pushes account for eight writes, two each, because a push makes a node and points the head at it.
- The four pops that had a value account for four writes, one each, because a pop only moves the head.
- The two pops that had a value and the two peeks that had a value account for six reads: four values read by the pops and two by the peeks.
- The peek on the empty stack reads nothing, which is why the guard is a size check and not a read.

The point of the counts is that none of the three calls depends on how deep the stack is. A push at size four hundred costs the same as a push at size four, and a peek at the bottom of a long stack is impossible at any price.

## The empty case

An empty stack is not a special structure, it is the state every stack starts in and returns to, and it is where the three calls stop being total. This row writes the empty case twice, on purpose.

The first form is the throwing one: pop and peek on an empty stack throw, and the caller is expected to have checked the size. That is what the compiled stack does, and it is what the tests assert.

The second form is the guarded one: a script replay checks the size before every pop and every peek and records a sentinel when there is nothing to answer. That is what the lesson script does, because a script is data and a script with a pop too many should be answered rather than crashed.

Both forms are correct, and the difference is who is responsible for the empty case: the caller in the first, the replay in the second. What is never correct is a pop that returns a stale value or a peek that reads a slot that was never written.

## What the answer has to keep true

- Push adds at the top, pop removes from the top, and peek does neither.
- Peek called twice answers the same value and leaves the size unchanged.
- Pushing one to five and popping everything answers five, four, three, two, one.
- A pop or a peek on an empty stack is refused by the compiled stack and recorded as none by the script replay.
- The answers on the lesson match a library deque on the same script, and on three hundred random scripts.
- The counts are twelve writes and six reads on the lesson, which is two writes per push and one per pop.

## Where this goes next

The next row matches parentheses with this stack, and every row after it uses the same three calls with a different rule about when to pop. The counts in this row are the last time the chapter measures the calls themselves.
