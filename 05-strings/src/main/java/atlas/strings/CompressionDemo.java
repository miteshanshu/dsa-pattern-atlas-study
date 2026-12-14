package atlas.strings;

import java.util.Arrays;

public final class CompressionDemo {
    private CompressionDemo() { }

    public static void main(String[] args) {
        char[] values = "aabbbcccccccccc".toCharArray();
        int length = RunLengthCompression.inPlace(values);
        System.out.println(length);
        System.out.println(new String(values, 0, length));
        var runs = RunLengthCompression.runs("a12".toCharArray());
        System.out.println(runs);
        System.out.println(new String(RunLengthCompression.expand(runs)));
        System.out.println(RunLengthCompression.longestRun("abbcccddddeeeeedcba"));
        System.out.println(Arrays.toString(RunLengthCompression.allocated(new char[0])));
    }
}
