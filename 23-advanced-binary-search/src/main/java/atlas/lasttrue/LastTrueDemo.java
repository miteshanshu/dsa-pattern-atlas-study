package atlas.lasttrue;

/** Prints the row's lesson, the array boundary and both practice answers. */
public final class LastTrueDemo {
    private LastTrueDemo() { }

    public static void main(String[] args) {
        int last = LastTrue.lastTrue(0, 7, x -> x <= 3);
        int first = LastTrue.firstFalse(0, 7, x -> x <= 3);
        System.out.println("last " + last + " first " + first);

        int[] values = {1, 2, 2, 2, 5};
        System.out.println("atmost " + LastTrue.lastAtMost(values, 2)
                + " count " + LastTrue.countAtMost(values, 2));

        System.out.println("q1608 " + Q1608.specialArray(new int[] {3, 5})
                + " then " + Q1608.specialArray(new int[] {0, 0})
                + " then " + Q1608.specialArray(new int[] {0, 4, 3, 0, 4}));

        System.out.println("q1898 " + Q1898.maximumRemovals("abcacb", "ab", new int[] {3, 1, 0})
                + " then " + Q1898.maximumRemovals("abcbddddd", "abcd", new int[] {3, 2, 1, 4, 5, 6})
                + " then " + Q1898.maximumRemovals("abcab", "abc", new int[] {0, 1, 2, 3, 4}));
    }
}
