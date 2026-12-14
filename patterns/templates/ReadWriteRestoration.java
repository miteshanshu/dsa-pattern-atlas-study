package atlas.patterns;

import java.util.Objects;

/** Exact zero-restoration template; not a generic stable partition of tagged records. */
public final class ReadWriteRestoration {
    private ReadWriteRestoration() {}

    public static int restore(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        for (int read = 0; read < values.length; read++) {
            int current = values[read];
            if (current != 0) values[write++] = current;
        }
        for (int at = write; at < values.length; at++) values[at] = 0;
        return write;
    }
}
