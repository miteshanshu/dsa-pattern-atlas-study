package atlas.atpref;

/** Prints the lesson, both routes, the oracle and both problems' official examples. */
public final class PrefDemo {

    private PrefDemo() {
    }

    public static void main(String[] args) {
        System.out.println("lesson: five, six, seven");
        System.out.println("shifting " + PrefWalk.andRange(5, 7));
        System.out.println("masking " + PrefWalk.byMask(5, 7));
        System.out.println("oracle " + PrefOracle.andRange(5, 7));
        System.out.println("all agree " + (PrefWalk.andRange(5, 7).result() == PrefWalk.byMask(5, 7).result()
                && PrefWalk.byMask(5, 7).result() == PrefOracle.andRange(5, 7)));
        System.out.println("201 first -> " + Q201.rangeBitwiseAnd(5, 7));
        System.out.println("201 second -> " + Q201.rangeBitwiseAnd(0, 0));
        System.out.println("201 third -> " + Q201.rangeBitwiseAnd(1, 2147483647));
        System.out.println("1680 first -> " + Q1680.concatenatedBinary(1));
        System.out.println("1680 second -> " + Q1680.concatenatedBinary(3));
        System.out.println("1680 third -> " + Q1680.concatenatedBinary(12));
    }
}
