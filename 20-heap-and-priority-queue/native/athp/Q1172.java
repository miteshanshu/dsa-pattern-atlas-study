package atlas.athp;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;

/** LeetCode 1172. Dinner Plate Stacks. */
public final class Q1172 {

    private final int capacity;
    private final List<Deque<Integer>> stacks = new ArrayList<>();
    private final PriorityQueue<Integer> withRoom = new PriorityQueue<>();
    private final PriorityQueue<Integer> nonEmpty = new PriorityQueue<>(Comparator.reverseOrder());

    /** Builds the stacks, each of which holds at most the given number of plates. */
    public Q1172(int capacity) {
        this.capacity = capacity;
    }

    /** Puts a plate on the leftmost stack that has room. */
    public void push(int val) {
        while (!withRoom.isEmpty() && stacks.get(withRoom.peek()).size() >= capacity) {
            withRoom.poll();
        }
        int index = withRoom.isEmpty() ? stacks.size() : withRoom.poll();
        if (index == stacks.size()) {
            stacks.add(new ArrayDeque<>());
        }
        stacks.get(index).push(val);
        if (stacks.get(index).size() < capacity) {
            withRoom.add(index);
        }
        nonEmpty.add(index);
    }

    /** Takes the plate off the rightmost stack that holds one. */
    public int pop() {
        while (!nonEmpty.isEmpty() && stacks.get(nonEmpty.peek()).isEmpty()) {
            nonEmpty.poll();
        }
        if (nonEmpty.isEmpty()) {
            return -1;
        }
        int index = nonEmpty.peek();
        int value = stacks.get(index).pop();
        if (stacks.get(index).isEmpty()) {
            nonEmpty.poll();
        }
        withRoom.add(index);
        return value;
    }

    /** Takes the plate off the given stack, or returns minus one when it holds none. */
    public int popAtStack(int index) {
        if (index >= stacks.size() || stacks.get(index).isEmpty()) {
            return -1;
        }
        int value = stacks.get(index).pop();
        withRoom.add(index);
        return value;
    }
}
