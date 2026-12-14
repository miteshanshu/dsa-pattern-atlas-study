[Stack](../README.md) | [Repository root](../../README.md)

# The lesson script, step by step

## The twelve steps

The script is push two, push seven, peek, push five, pop, peek, pop, pop, peek, push nine, pop, pop. It is replayed against the chain stack, and every step below is the output of the demo.

![Diagram: Twelve steps](../diagrams/ls-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Twelve steps"]
 A --> B["Four pushes, four pops"]
 B --> C["Two peeks with a value"]
 C --> D["One peek at nothing"]
 D --> E["Twelve writes, six reads"]
```

</details>

## One step at a time

- Push two. Contents two.
- Push seven. Contents two, seven.
- Peek answers seven. Contents two, seven.
- Push five. Contents two, seven, five.
- Pop answers five. Contents two, seven.
- Peek answers seven. Contents two, seven.
- Pop answers seven. Contents two.
- Pop answers two. Contents empty.
- Peek answers none, because there is no top.
- Push nine. Contents nine.
- Pop answers nine. Contents empty.
- Pop answers none, because there is no top.

The answers in order are seven, five, seven, seven, two, none, nine, none. The stack ends empty, which is what the script's four pushes and four pops promise.

## Where the counts come from

- Four pushes make eight writes, two each: one for the new node's link and one for the head.
- Four pops with a value make four writes, one each: the head moves to the next node.
- The two peeks with a value and the four pops with a value make six reads, one each.
- The peek on the empty stack makes no read, because the guard answers before the top is touched.
- The two pops on the empty stack make no write, for the same reason.

Twelve writes and six reads is the whole cost of the script, and none of it depends on how deep the stack was at any moment.

## The same script at scale

A hundred pushes followed by a hundred pops is the same script with the pushes and the pops separated.

- The hundred pushes make two hundred writes.
- The hundred pops make a hundred writes and a hundred reads.
- The stack ends empty, and the answers are the pushes in reverse: a hundred down to one.
- Nothing in the counts depends on the values, only on how many pushes and how many pops there were.

## What the numbers say

The three calls are constant time each, and the constants are small: two writes to add, one write to remove, one read to look. That is why the rest of the chapter spends no more space on the cost of the calls and all of it on when to make them.
