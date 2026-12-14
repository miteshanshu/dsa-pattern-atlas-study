package atlas.athistory;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * An undo history with two stacks: every applied change goes on the undo stack,
 * an undo moves it to the redo stack, and a new change clears the redo stack so
 * the future that was undone cannot come back.
 */
public final class UndoHistory {
    private final Deque<String> done = new ArrayDeque<>();
    private final Deque<String> undone = new ArrayDeque<>();
    private String state;
    private int visits;
    private int backs;
    private int forwards;

    public UndoHistory(String initial) {
        state = initial;
    }

    public void apply(String change) {
        done.push(state);
        state = change;
        undone.clear();
        visits++;
    }

    public String undo() {
        if (done.isEmpty()) {
            return state;
        }
        undone.push(state);
        state = done.pop();
        backs++;
        return state;
    }

    public String redo() {
        if (undone.isEmpty()) {
            return state;
        }
        done.push(state);
        state = undone.pop();
        forwards++;
        return state;
    }

    public String state() {
        return state;
    }

    public HistoryStats stats() {
        return new HistoryStats(visits, backs, forwards, done.size() + undone.size() + 1);
    }
}
