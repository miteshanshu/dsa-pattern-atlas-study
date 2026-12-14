package atlas.athistory;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Browser history with two stacks: one holds the pages behind the current one,
 * newest first, and one holds the pages ahead of it, so a visit clears the
 * forward stack and a back or forward step moves one page between them.
 */
public final class BrowserHistory {
    private final Deque<String> behind = new ArrayDeque<>();
    private final Deque<String> ahead = new ArrayDeque<>();
    private String current;
    private int visits;
    private int backs;
    private int forwards;

    public BrowserHistory(String homepage) {
        current = homepage;
    }

    public void visit(String url) {
        behind.push(current);
        current = url;
        ahead.clear();
        visits++;
    }

    public String back(int steps) {
        while (steps > 0 && !behind.isEmpty()) {
            ahead.push(current);
            current = behind.pop();
            steps--;
            backs++;
        }
        return current;
    }

    public String forward(int steps) {
        while (steps > 0 && !ahead.isEmpty()) {
            behind.push(current);
            current = ahead.pop();
            steps--;
            forwards++;
        }
        return current;
    }

    public String current() {
        return current;
    }

    public HistoryStats stats() {
        return new HistoryStats(visits, backs, forwards, behind.size() + ahead.size() + 1);
    }
}
