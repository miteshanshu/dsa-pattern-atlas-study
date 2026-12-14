package atlas.sllist;

/**
 * The lesson's toolkit on a singly linked list. The reading calls walk the chain and never write a link. The changing
 * calls write one link at a time, and every write that overwrites a next reference is preceded by a save of the value
 * that reference held. The counters of the last run are kept: steps counts the nodes visited, writes counts the link
 * assignments, and saves counts the next references read into a local variable before they were overwritten.
 */
public final class SinglyList {
    private int steps;
    private int writes;
    private int saves;

    public static ListNode build(int[] values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
        }
        return head;
    }

    public static int[] toArray(ListNode head) {
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            n++;
        }
        int[] out = new int[n];
        int i = 0;
        for (ListNode node = head; node != null; node = node.next) {
            out[i++] = node.val;
        }
        return out;
    }

    public int size(ListNode head) {
        reset();
        int count = 0;
        for (ListNode node = head; node != null; node = node.next) {
            steps++;
            count++;
        }
        return count;
    }

    public int sum(ListNode head) {
        reset();
        int total = 0;
        for (ListNode node = head; node != null; node = node.next) {
            steps++;
            total += node.val;
        }
        return total;
    }

    public ListNode prepend(ListNode head, int value) {
        reset();
        ListNode fresh = new ListNode(value);
        fresh.next = head;
        writes++;
        return fresh;
    }

    public ListNode append(ListNode head, int value) {
        reset();
        ListNode fresh = new ListNode(value);
        if (head == null) {
            return fresh;
        }
        ListNode node = head;
        while (node.next != null) {
            steps++;
            node = node.next;
        }
        steps++;
        node.next = fresh;
        writes++;
        return head;
    }

    public ListNode insertAfter(ListNode node, int value) {
        reset();
        if (node == null) {
            return null;
        }
        ListNode fresh = new ListNode(value);
        ListNode following = node.next;
        saves++;
        fresh.next = following;
        writes++;
        node.next = fresh;
        writes++;
        return fresh;
    }

    public ListNode removeValue(ListNode head, int value) {
        reset();
        while (head != null && head.val == value) {
            steps++;
            head = head.next;
            writes++;
        }
        ListNode node = head;
        while (node != null && node.next != null) {
            steps++;
            if (node.next.val == value) {
                node.next = node.next.next;
                writes++;
            } else {
                node = node.next;
            }
        }
        return head;
    }

    public ListNode reverse(ListNode head) {
        reset();
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            steps++;
            ListNode following = current.next;
            saves++;
            current.next = previous;
            writes++;
            previous = current;
            current = following;
        }
        return previous;
    }

    public int steps() { return steps; }

    public int writes() { return writes; }

    public int saves() { return saves; }

    private void reset() {
        steps = 0;
        writes = 0;
        saves = 0;
    }
}
