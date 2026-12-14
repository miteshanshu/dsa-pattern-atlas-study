package atlas.atgray;

import java.util.Arrays;

/** Prints the lesson sequence, both directions, the oracle and both problems' official examples. */
public final class GrayDemo {

    private GrayDemo() {
    }

    public static void main(String[] args) {
        System.out.println("lesson: three bits");
        System.out.println("sequence " + Arrays.toString(GrayWalk.sequence(3)));
        System.out.println("build " + GrayWalk.build(3));
        System.out.println("oracle " + Arrays.toString(GrayOracle.sequence(3)));
        System.out.println("encode five -> " + GrayWalk.encode(5));
        System.out.println("decode seven -> " + GrayWalk.decode(7));
        System.out.println("all agree " + (Arrays.equals(GrayWalk.sequence(3), GrayOracle.sequence(3))
                && GrayWalk.decode(GrayWalk.encode(5)) == 5));
        System.out.println("89 first -> " + Arrays.toString(Q89.grayCode(2)));
        System.out.println("89 second -> " + Arrays.toString(Q89.grayCode(1)));
        System.out.println("1611 first -> " + Q1611.minimumOneBitOperations(3));
        System.out.println("1611 second -> " + Q1611.minimumOneBitOperations(6));
    }
}
