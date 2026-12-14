package atlas.oddeven;

import java.util.ArrayDeque;
import java.util.Deque;

/** Problem 1670, Design Front Middle Back Queue: two deques holding the two halves. */
public final class Q1670 {
    private final Deque<Integer> front = new ArrayDeque<>();
    private final Deque<Integer> back = new ArrayDeque<>();

    private void balance() {
        while (front.size() > back.size()) {
            back.addFirst(front.pollLast());
        }
        while (back.size() > front.size() + 1) {
            front.addLast(back.pollFirst());
        }
    }

    public void pushFront(int value) {
        front.addFirst(value);
        balance();
    }

    public void pushMiddle(int value) {
        if (front.size() < back.size()) {
            front.addLast(value);
        } else {
            back.addFirst(value);
        }
        balance();
    }

    public void pushBack(int value) {
        back.addLast(value);
        balance();
    }

    public int popFront() {
        if (front.isEmpty() && back.isEmpty()) {
            return -1;
        }
        int answer = front.isEmpty() ? back.pollFirst() : front.pollFirst();
        balance();
        return answer;
    }

    public int popMiddle() {
        if (front.isEmpty() && back.isEmpty()) {
            return -1;
        }
        int answer = front.size() == back.size() ? front.pollLast() : back.pollFirst();
        balance();
        return answer;
    }

    public int popBack() {
        if (front.isEmpty() && back.isEmpty()) {
            return -1;
        }
        int answer = back.pollLast();
        balance();
        return answer;
    }

    /** The whole queue from front to back, for the demo and the tests. */
    public String contents() {
        StringBuilder out = new StringBuilder();
        for (int value : front) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(value);
        }
        for (int value : back) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(value);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }
}
