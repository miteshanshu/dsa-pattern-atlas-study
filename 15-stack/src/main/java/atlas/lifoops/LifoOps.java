package atlas.lifoops;

/** The three calls a last in first out structure answers, plus the size and a printable contents. */
public interface LifoOps {
    void push(int value);

    int pop();

    int peek();

    int size();

    String contents();
}
