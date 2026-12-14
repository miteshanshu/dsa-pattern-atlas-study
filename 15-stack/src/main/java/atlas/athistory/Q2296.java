package atlas.athistory;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 2296. Design a Text Editor: the text left of the cursor and the text right of
 * it are kept on two stacks, so a cursor move is a transfer and a delete is a
 * pop, exactly as a browser moves pages between its two stacks.
 */
public final class Q2296 {
    private final Deque<Character> left = new ArrayDeque<>();
    private final Deque<Character> right = new ArrayDeque<>();

    public void addText(String text) {
        for (int i = 0; i < text.length(); i++) {
            left.push(text.charAt(i));
        }
    }

    public int deleteText(int k) {
        int removed = 0;
        while (k > 0 && !left.isEmpty()) {
            left.pop();
            removed++;
            k--;
        }
        return removed;
    }

    public String cursorLeft(int k) {
        while (k > 0 && !left.isEmpty()) {
            right.push(left.pop());
            k--;
        }
        return lastTen();
    }

    public String cursorRight(int k) {
        while (k > 0 && !right.isEmpty()) {
            left.push(right.pop());
            k--;
        }
        return lastTen();
    }

    private String lastTen() {
        StringBuilder out = new StringBuilder();
        int take = Math.min(10, left.size());
        Character[] tail = new Character[take];
        for (int i = 0; i < take; i++) {
            tail[i] = left.pop();
        }
        for (int i = take - 1; i >= 0; i--) {
            out.append(tail[i]);
            left.push(tail[i]);
        }
        return out.toString();
    }
}
