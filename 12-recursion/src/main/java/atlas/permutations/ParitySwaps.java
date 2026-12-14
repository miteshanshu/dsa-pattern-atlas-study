package atlas.permutations;

/** Standalone solution: one call fixes one digit position by swapping in each later digit of the same parity, and swaps back. A leaf reads the digits as a number, and the call returns the largest. A swap between digits of different parity is refused. */
public final class ParitySwaps {
    public int largestInteger(int num) {
        return (int) best(Integer.toString(num).toCharArray(), 0, new int[1]);
    }

    /** The calls made for this number, counted by running the search. */
    public int calls(int num) {
        int[] calls = new int[1];
        best(Integer.toString(num).toCharArray(), 0, calls);
        return calls[0];
    }

    private long best(char[] d, int index, int[] calls) {
        calls[0]++;
        if (index == d.length) {
            long value = 0;
            for (char c : d) value = value * 10 + (c - '0');
            return value;
        }
        long top = -1;
        for (int j = index; j < d.length; j++) {
            if ((d[j] - d[index]) % 2 != 0) continue;
            char t = d[index];
            d[index] = d[j];
            d[j] = t;
            top = Math.max(top, best(d, index + 1, calls));
            t = d[index];
            d[index] = d[j];
            d[j] = t;
        }
        return top;
    }
}
