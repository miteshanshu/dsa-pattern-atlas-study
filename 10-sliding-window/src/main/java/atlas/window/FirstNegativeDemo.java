package atlas.window;

import java.util.Arrays;

public final class FirstNegativeDemo {
    private FirstNegativeDemo() { }
    public static void main(String[] args) {
        int[] input = {4, -2, -9, 0, 5, -3, 7};
        System.out.println(Arrays.toString(FirstNegativeWindow.indices(input, 3)));
        System.out.println(Arrays.toString(FirstNegativeWindow.values(input, 3)));
        FirstNegativeStream stream = new FirstNegativeStream(3);
        for (int value : input) {
            stream.accept(value).ifPresent(w -> System.out.println(
                    "[" + w.start() + ", " + w.endExclusive() + ") first="
                    + w.firstNegativeIndex() + " value=" + w.firstNegativeValue()));
        }
    }
}
