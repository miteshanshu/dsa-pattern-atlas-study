package atlas.attask;

/** 2582. Pass the Pillow. */
public final class Q2582 {

    private Q2582() {
    }

    /** The person holding the pillow after the given number of seconds, replayed one second at a time. */
    public static int passThePillow(int n, int time) {
        if (n < 2) {
            throw new IllegalArgumentException("a line holds two people or more");
        }
        if (time < 1) {
            throw new IllegalArgumentException("at least one second passes");
        }
        int holder = 1;
        int direction = 1;
        for (int second = 0; second < time; second++) {
            if (holder + direction < 1 || holder + direction > n) {
                direction = -direction;
            }
            holder += direction;
        }
        return holder;
    }
}
