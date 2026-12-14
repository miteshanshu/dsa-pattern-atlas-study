# Merge Sort

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/22-sort-linked-list.md) | [Root](../README.md)

## Central idea and why it works

Merge sort cuts a sequence in half, sorts each half the same way, and merges the two sorted halves into one. The merge is the whole idea: if both halves are in order, the smallest value of the whole sequence is one of the two front values, so the next element of the answer is decided by looking at two elements and nothing else.

On a chain the technique is the natural sort rather than a compromise, because a chain cannot be indexed and cannot be read from the middle. Cutting a chain is one write and merging two chains is one pass, so nothing in the sort needs random access. On an array the same technique works and is the reason merge sort is the standard stable sort.

![Diagram: Split, sort, merge, repeat](diagrams/merge-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Split the chain at the middle"]
 A --> B["Sort both halves"]
 B --> C["Merge two sorted runs"]
 C --> D["Repeat until one run"]
 D --> E["n log n time, log n depth"]
```

</details>

## Recognition and preconditions

Use this when a sequence has to be put in order and it can only be walked forwards, or when the sort has to be stable.

- The sequence must be cuttable, which for a chain means its links are writable.
- The middle must be found by a walk, not by an index: one reference at one step and another at two.
- The halves must be cut apart before they are merged, or the merge walks into the other half.
- The merge must attach the rest of a spent run in one write, because that run is already sorted.
- Equal values must take the left element, or the sort is correct and unstable.

## Template implementation

The template is the top down sort from the linked-list chapter. The split is the slow and fast walk, the merge uses a dummy node so the first attachment needs no special case, and the counters are kept apart from the logic.

```java
    public SortNode byMergeSort(SortNode head) {
        reset();
        return sort(head);
    }

    private SortNode sort(SortNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        SortNode slow = head;
        SortNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            moves += 2;
        }
        SortNode second = slow.next;
        slow.next = null;
        writes++;
        splits++;
        SortNode left = sort(head);
        SortNode right = sort(second);
        return merge(left, right);
    }

    private SortNode merge(SortNode a, SortNode b) {
        merges++;
        SortNode dummy = new SortNode(0);
        SortNode tail = dummy;
        while (a != null && b != null) {
            if (a.value <= b.value) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
            writes++;
            moves++;
        }
        tail.next = a != null ? a : b;
        writes++;
        return dummy.next;
    }
```

## Complexity and when to choose it

Time is n log n in every case, because the split tree has log n levels and every level merges n nodes once. Extra space is the log n frames of the recursion, or none at all beyond a few references in the bottom up form.

Choose it over a value array when the nodes are what is being ordered, or when a node carries a payload that has to travel with its value. Choose the value array when the sequence holds plain numbers and the cheapest route matters more than the shape.

## Where it goes wrong

- Splitting at the wrong node, which makes one half empty and recurses forever.
- Forgetting the cut, so the merge never reaches the end of a half.
- Advancing both runs after taking one node, which drops a node.
- Writing the rest of a spent run node by node instead of attaching it once.
- Taking the right node on a tie, which sorts correctly and orders equal values wrongly.
- Rebuilding nodes instead of relinking them, which turns an n log n sort into an n log n copy.
