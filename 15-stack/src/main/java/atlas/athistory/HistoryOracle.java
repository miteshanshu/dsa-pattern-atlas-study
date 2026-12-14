package atlas.athistory;

import java.util.ArrayList;
import java.util.List;

/** The list-and-pointer history both stack forms are checked against. */
public final class HistoryOracle {
    private final List<String> pages = new ArrayList<>();
    private int at;

    public HistoryOracle(String homepage) {
        pages.add(homepage);
        at = 0;
    }

    public void visit(String url) {
        while (pages.size() > at + 1) {
            pages.remove(pages.size() - 1);
        }
        pages.add(url);
        at = pages.size() - 1;
    }

    public String back(int steps) {
        at = Math.max(0, at - steps);
        return pages.get(at);
    }

    public String forward(int steps) {
        at = Math.min(pages.size() - 1, at + steps);
        return pages.get(at);
    }

    public String current() {
        return pages.get(at);
    }

    public int size() {
        return pages.size();
    }
}
