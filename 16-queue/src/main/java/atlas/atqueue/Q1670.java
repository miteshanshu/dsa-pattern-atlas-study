package atlas.atqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 1670. Design Front Middle Back Queue: the front half and the back half are two deques, and the
 * middle is whichever end of the two sits on the boundary, so every operation touches one end.
 */
public final class Q1670 {
    private final Deque<Integer> front = new ArrayDeque<>();
    private final Deque<Integer> back = new ArrayDeque<>();

    public void pushFront(int val) {
        front.addFirst(val);
        balance();
    }

    public void pushMiddle(int val) {
        if (size() % 2 == 0) {
            back.addFirst(val);
        } else {
            back.addFirst(front.removeLast());
            back.addFirst(val);
        }
        balance();
    }

    public void pushBack(int val) {
        back.addLast(val);
        balance();
    }

    public int popFront() {
        if (size() == 0) {
            return -1;
        }
        int value = front.isEmpty() ? back.removeFirst() : front.removeFirst();
        balance();
        return value;
    }

    public int popMiddle() {
        if (size() == 0) {
            return -1;
        }
        int value = front.isEmpty() ? back.removeFirst() : front.removeLast();
        balance();
        return value;
    }

    public int popBack() {
        if (size() == 0) {
            return -1;
        }
        int value = back.isEmpty() ? front.removeLast() : back.removeLast();
        balance();
        return value;
    }

    public int size() {
        return front.size() + back.size();
    }

    private void balance() {
        int total = size();
        int want = (total + 1) / 2;
        while (front.size() > want) {
            back.addFirst(front.removeLast());
        }
        while (front.size() < want && !back.isEmpty()) {
            front.addLast(back.removeFirst());
        }
    }
}
