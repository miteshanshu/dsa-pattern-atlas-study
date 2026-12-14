# Recursive Pointer Reversal

## What it is

A technique that reverses a chain by walking to the end with calls and rewiring on the way back. Each call answers the new head, which is the last node of the chain, so the frame above can point its own node at the answer. The chain is never copied and no second walk is needed.

![Diagram: Recursive pointer reversal](diagrams/recursive-pointer-reversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One frame per node"]
 A --> B["The frame keeps its node"]
 B --> C["Recurse on the rest"]
 C --> D["Rewire on the way back"]
 D --> E["Return the new head"]
 E --> F["Depth is the length"]
```

</details>

## When to use it

- The chain has to be reversed and a recursion is already the natural form, for example because the work needs the last node before the first can be rewired.
- The input is short enough that a stack as deep as the chain is acceptable. In Java a recursion of n calls uses n frames, and a chain of a hundred thousand nodes will not survive it.
- The rewiring has to happen on the way back, because the node that has to be pointed at is the one the deeper call just finished with.

Do not use it when the chain can be long and the space has to stay constant: the walk with three cursors does the same work with no stack. The row that teaches the walk owns that comparison, and the honest answer is that the recursion buys clarity at the price of a stack.

## Template implementation

The template below is the shape every use of this technique starts from: a base case that answers nothing, a call on the rest of the chain, a rewire, and an answer that is the new head.

```java
public final class RecursivePointerTemplate {
    public static final class Node {
        public int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Node head;
    private long calls;
    private long writes;

    public long calls() {
        return calls;
    }

    public long writes() {
        return writes;
    }

    public void reset() {
        calls = 0;
        writes = 0;
    }

    public Node reverse() {
        head = reverseFrom(head);
        return head;
    }

    private Node reverseFrom(Node node) {
        calls++;
        if (node == null || node.next == null) return node;
        Node rest = reverseFrom(node.next);
        node.next.next = node;
        writes++;
        node.next = null;
        writes++;
        return rest;
    }

    public Node reverseFirstK(int k) {
        Node[] after = new Node[1];
        head = reverseK(head, k, after);
        return head;
    }

    private Node reverseK(Node node, int remaining, Node[] after) {
        calls++;
        if (node == null) return null;
        if (remaining <= 1 || node.next == null) {
            after[0] = node.next;
            return node;
        }
        Node rest = reverseK(node.next, remaining - 1, after);
        node.next.next = node;
        writes++;
        node.next = after[0];
        writes++;
        return rest;
    }
}
```

## Three questions to ask before using it

1. What does each call have to answer so that the frame above can do its one write? For a reversal it is the new head. For a flattening it is the last node. For an interleave it is nothing, because the shared cursor carries the position.
2. Where does the state that moves in the other direction live? A recursion can pass state down, not up. A cursor that has to move forward while the calls unwind needs a place every frame can see, such as a one-element array.
3. What ends the chain? After the rewiring, the node that used to be the head still points somewhere. Each use has to say which node closes the list.

## What it does not promise

It does not make the code shorter than the walk for a plain reversal, and in Java it does not save the stack: the plain recursion and the accumulator form both use one frame per node, and the accumulator form uses one more frame for the empty chain at the end. Java has no tail-call elimination, so the accumulator form is a different way of writing the loop, not a cheaper one.

It also does not promise to be the answer for long inputs. The official problem for reversing a chain allows five thousand nodes, which a recursion of five thousand frames survives; the problem that allows fifty thousand is the reorder, and the page that solves it says plainly that the recursion is the readable choice and the walk is the constant-space one.

## Where it is used

- The chapter's own lesson, Reverse Recursively, which reverses a whole chain, reverses with an accumulator, and reverses only the first k nodes.
- LeetCode 2, Add Two Numbers, where the unwind carries the carry back up and each frame builds its node when the answer comes back.
- LeetCode 143, Reorder List, where the unwind supplies the nodes of the back half in the order they are needed.
- LeetCode 114, Flatten Binary Tree to Linked List, where the same idea is used on a node with two references and the call answers the last node of what it built.
