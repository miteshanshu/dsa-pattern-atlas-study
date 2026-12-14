package atlas.atbst;

import java.util.Iterator;

/**
 * 284. Peeking Iterator.
 *
 * <p>A peek is the next value seen without consuming it, so the iterator remembers one value and
 * hands it back on the following next. The remembered value is the whole cost of the feature.</p>
 */
public final class Q284 {

    private final Iterator<Integer> source;
    private Integer held;

    /** Wraps an iterator so that its next value can be seen first. */
    public Q284(Iterator<Integer> source) {
        this.source = source;
    }

    /** Whether a value remains, including the remembered one. */
    public boolean hasNext() {
        return held != null || source.hasNext();
    }

    /** The next value, without consuming it. */
    public int peek() {
        if (held == null) {
            held = source.next();
        }
        return held;
    }

    /** The next value, consumed. */
    public int next() {
        if (held != null) {
            int value = held;
            held = null;
            return value;
        }
        return source.next();
    }
}
