package atlas.atpow;

import java.util.Arrays;

/** Prints the lesson, the counters of each check, the oracle and both problems' official examples. */
public final class PowDemo {

    private PowDemo() {
    }

    public static void main(String[] args) {
        int value = 16;
        System.out.println("lesson: sixteen over five bits, checked three ways");
        PowStats clearing = PowCheck.byClearing(value);
        PowStats counting = PowCheck.byCounting(value);
        PowStats builtIn = PowCheck.byBuiltIn(value);
        System.out.println("clearing " + clearing.power() + " counters " + clearing);
        System.out.println("counting " + counting.power() + " counters " + counting);
        System.out.println("built in " + builtIn.power() + " counters " + builtIn);
        System.out.println("oracle " + PowOracle.isPower("10000"));
        System.out.println("all three agree " + (clearing.power() == counting.power()
                && counting.power() == builtIn.power()
                && builtIn.power() == PowOracle.isPower("10000")));
        System.out.println("231 one -> " + Q231.isPowerOfTwo(1));
        System.out.println("231 sixteen -> " + Q231.isPowerOfTwo(16));
        System.out.println("231 three -> " + Q231.isPowerOfTwo(3));
        System.out.println("338 two -> " + Arrays.toString(Q338.countBits(2)));
        System.out.println("338 five -> " + Arrays.toString(Q338.countBits(5)));
    }
}
