public final class StableReadWrite {
    private StableReadWrite() {}
    public static int remove(int[] values, int removed) {
        java.util.Objects.requireNonNull(values, "values");
        int write = 0;
        for (int read = 0; read < values.length; read++)
            if (values[read] != removed) values[write++] = values[read];
        return write;
    }
}
