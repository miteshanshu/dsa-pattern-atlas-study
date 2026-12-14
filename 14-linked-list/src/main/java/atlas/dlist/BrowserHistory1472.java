package atlas.dlist;

/**
 * Browser history as a doubly linked list of pages with one pointer at the current page.
 * Visiting a page cuts everything after it, so the forward chain is cleared by one assignment.
 */
public final class BrowserHistory1472 {
    private static final class Page {
        final String url;
        Page prev;
        Page next;

        Page(String url) {
            this.url = url;
        }
    }

    private Page current;

    public BrowserHistory1472(String homepage) {
        current = new Page(homepage);
    }

    public void visit(String url) {
        Page page = new Page(url);
        current.next = null;
        page.prev = current;
        current.next = page;
        current = page;
    }

    public String back(int steps) {
        while (steps > 0 && current.prev != null) {
            current = current.prev;
            steps--;
        }
        return current.url;
    }

    public String forward(int steps) {
        while (steps > 0 && current.next != null) {
            current = current.next;
            steps--;
        }
        return current.url;
    }

    public String url() {
        return current.url;
    }

    public static String demo() {
        BrowserHistory1472 history = new BrowserHistory1472("leetcode.com");
        history.visit("google.com");
        history.visit("facebook.com");
        history.visit("youtube.com");
        StringBuilder out = new StringBuilder();
        out.append(history.back(1)).append(' ');
        out.append(history.back(1)).append(' ');
        out.append(history.forward(1)).append(' ');
        history.visit("linkedin.com");
        out.append(history.forward(2)).append(' ');
        out.append(history.back(2)).append(' ');
        out.append(history.back(7));
        return out.toString();
    }
}
