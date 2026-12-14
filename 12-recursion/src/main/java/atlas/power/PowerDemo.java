package atlas.power;

/** Prints actual results of the power classes and the official examples of the practice problems. */
public final class PowerDemo {
    private PowerDemo() { }

    public static void main(String[] args) {
        System.out.println("linear(3,5)=" + PowerDivideAndConquer.linear(3, 5, 1000) + " twoCalls(3,5)=" + PowerDivideAndConquer.twoCalls(3, 5, 1000) + " reuse(3,5)=" + PowerDivideAndConquer.reuse(3, 5, 1000));
        System.out.println("linear calls(5)=" + PowerDivideAndConquer.linearCallCount(5) + " twoCalls calls(5)=" + PowerDivideAndConquer.twoCallsCallCount(5) + " reuse calls(5)=" + PowerDivideAndConquer.reuseCallCount(5));
        for (String e : PowerDivideAndConquer.returnTrace(3, 5, 1000)) System.out.println("reuse trace " + e);
        System.out.println("squaring(3,5)=" + RecursiveBinaryExponentiation.power(3, 5, 1000) + " bits(5)=" + RecursiveBinaryExponentiation.exponentBits(5) + " calls(5)=" + RecursiveBinaryExponentiation.callCount(5) + " multiplications(5)=" + RecursiveBinaryExponentiation.multiplicationCount(5));
        for (String e : RecursiveBinaryExponentiation.returnTrace(3, 5, 1000)) System.out.println("squaring trace " + e);
        System.out.println("2^10 mod 1000=" + RecursiveBinaryExponentiation.power(2, 10, 1000) + " 2^30 mod 1000000007=" + RecursiveBinaryExponentiation.power(2, 30, 1_000_000_007L));
        PowerOfThree p = new PowerOfThree();
        System.out.println("326 n=27 answer=" + p.isPowerOfThree(27));
        System.out.println("326 n=0 answer=" + p.isPowerOfThree(0));
        System.out.println("326 n=-1 answer=" + p.isPowerOfThree(-1));
        System.out.println("326 n=45 answer=" + p.isPowerOfThree(45));
        System.out.println("2550 n=3 answer=" + new MonkeyCollisions().monkeyMove(3));
        System.out.println("2550 n=4 answer=" + new MonkeyCollisions().monkeyMove(4));
        System.out.println("891 nums=[2, 1, 3] answer=" + new SubsequenceWidths().sumSubseqWidths(new int[] {2, 1, 3}));
        System.out.println("891 nums=[2] answer=" + new SubsequenceWidths().sumSubseqWidths(new int[] {2}));
    }
}
