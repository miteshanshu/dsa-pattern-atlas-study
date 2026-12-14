import java.util.ArrayDeque;

public final class FirstMatch {
    private FirstMatch() { }
    public static int[] negativePositions(int[] input, int width) {
        if (input == null) throw new NullPointerException("input");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        if (width > input.length) return new int[0];
        int[] positions = new int[input.length - width + 1];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < input.length; i++) {
            while (!queue.isEmpty() && queue.peekFirst() <= i - width) queue.removeFirst();
            if (input[i] < 0) queue.addLast(i);
            if (i >= width - 1) positions[i - width + 1] = queue.isEmpty() ? -1 : queue.peekFirst();
        }
        return positions;
    }
}
