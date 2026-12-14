package atlas.athistory;

/** Prints the lesson history, the undo form and the two practice problems. */
public final class HistoryDemo {
    private HistoryDemo() {}

    public static void main(String[] args) {
        BrowserHistory history = new BrowserHistory("a");
        history.visit("b");
        history.visit("c");
        String firstBack = history.back(1);
        String secondBack = history.back(5);
        String firstForward = history.forward(1);
        System.out.println("lesson  visit a, b, c, back 1, back 5, forward 1");
        System.out.println("back 1  " + firstBack);
        System.out.println("back 5  " + secondBack);
        System.out.println("fwd  1  " + firstForward);
        System.out.println("counts  " + history.stats());
        UndoHistory undo = new UndoHistory("s0");
        undo.apply("s1");
        undo.apply("s2");
        undo.undo();
        System.out.println("undo    state " + undo.state());
        undo.redo();
        System.out.println("redo    state " + undo.state());
        Q2296 editor = new Q2296();
        editor.addText("abcde");
        System.out.println("2296    left " + editor.cursorLeft(2));
        System.out.println("2296    delete " + editor.deleteText(1));
        System.out.println("2296    right " + editor.cursorRight(1));
        Q1656 stream = new Q1656();
        System.out.println("1656    " + stream.insert(3, "c"));
        System.out.println("1656    " + stream.insert(1, "a"));
        System.out.println("1656    " + stream.insert(2, "b"));
        System.out.println("1656    " + stream.insert(5, "e"));
    }
}
