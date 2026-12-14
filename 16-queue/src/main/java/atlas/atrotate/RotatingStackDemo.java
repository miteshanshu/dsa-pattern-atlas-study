package atlas.atrotate;

import java.util.List;

/** Prints the rotation lesson, the two-queue comparison, and the official examples of both problems. */
public final class RotatingStackDemo {
    private RotatingStackDemo() {}

    public static void main(String[] args) {
        RotatingStack stack = new RotatingStack(2);
        RotatingStackOracle oracle = new RotatingStackOracle();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        oracle.push(1);
        oracle.push(2);
        oracle.push(3);
        System.out.println("filled  size " + stack.size() + " queue " + stack.line() + " rotations " + stack.rotations());
        System.out.println("peek    " + stack.peek() + " " + oracle.peek() + " rotations " + stack.rotations());
        StringBuilder first = new StringBuilder();
        while (!stack.isEmpty()) {
            first.append(stack.pop()).append(' ');
            oracle.pop();
        }
        System.out.println("drain   " + first.toString().trim());
        stack.push(4);
        stack.push(5);
        oracle.push(4);
        oracle.push(5);
        System.out.println("push    4 5 size " + stack.size());
        StringBuilder second = new StringBuilder();
        while (!stack.isEmpty()) {
            second.append(stack.pop()).append(' ');
            oracle.pop();
        }
        System.out.println("second  " + second.toString().trim());
        System.out.println("counts  " + stack.stats());
        PairQueueStack pairs = new PairQueueStack(2);
        for (int value = 1; value <= 3; value++) {
            pairs.push(value);
        }
        while (!pairs.isEmpty()) {
            pairs.pop();
        }
        pairs.push(4);
        pairs.push(5);
        while (!pairs.isEmpty()) {
            pairs.pop();
        }
        System.out.println("pairs   " + pairs.stats());
        Q636 frames = new Q636();
        int[] first636 = frames.exclusiveTime(2, List.of("0:start:0", "1:start:2", "1:end:5", "0:end:6"));
        int[] second636 = frames.exclusiveTime(1, List.of("0:start:0", "0:start:2", "0:end:5", "0:start:6", "0:end:9", "0:end:12"));
        System.out.println("636     " + first636[0] + " " + first636[1] + " | " + second636[0]);
        Q1957 fancy = new Q1957();
        System.out.println("1957    " + fancy.makeFancy("leeetcode") + " " + fancy.makeFancy("aaabaaaa") + " " + fancy.makeFancy("aab"));
    }
}
