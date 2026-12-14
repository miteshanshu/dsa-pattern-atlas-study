public final class BrowserHistory {
    private static final class Page {
        final String url;
        Page prev;
        Page next;

        Page(String url) {
            this.url = url;
        }
    }

    private Page current;

    public BrowserHistory(String homepage) {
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
}
