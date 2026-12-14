package atlas.addtwo;

/** Prints the twenty first lesson's numbers and the official examples of the two problems. */
public final class AddDemo {
    public static void main(String[] args) {
        Adder adder = new Adder();
        DigitNode a = DigitChain.of(2, 4, 3);
        DigitNode b = DigitChain.of(5, 6, 4);
        System.out.println("three hundred and forty two plus four hundred and sixty five");
        System.out.println("  digits stored " + DigitChain.toText(a) + " and " + DigitChain.toText(b));
        System.out.println("  carry loop    " + DigitChain.toNumberText(adder.byCarryLoop(a, b))
                + " moves " + adder.moves() + " writes " + adder.writes() + " passes " + adder.passes());
        System.out.println("  array route   " + DigitChain.toNumberText(adder.byArray(a, b))
                + " moves " + adder.moves() + " writes " + adder.writes() + " passes " + adder.passes());
        System.out.println("  recursion     " + DigitChain.toNumberText(adder.byRecursion(a, b))
                + " moves " + adder.moves() + " writes " + adder.writes() + " passes " + adder.passes());
        DigitNode nine = DigitChain.of(9, 9);
        DigitNode one = DigitChain.of(1);
        System.out.println("ninety nine plus one, the carry that makes a new digit");
        System.out.println("  carry loop    " + DigitChain.toNumberText(adder.byCarryLoop(nine, one))
                + " moves " + adder.moves() + " writes " + adder.writes() + " passes " + adder.passes());
        System.out.println("zero plus zero " + DigitChain.toNumberText(adder.byCarryLoop(DigitChain.of(0), DigitChain.of(0))));
        System.out.println("Plus One 66");
        PlusOne66 plusOne = new PlusOne66();
        System.out.println("  one two three     " + java.util.Arrays.toString(plusOne.plusOne(new int[] {1, 2, 3})));
        System.out.println("  four three two one " + java.util.Arrays.toString(plusOne.plusOne(new int[] {4, 3, 2, 1})));
        System.out.println("  four nines       " + java.util.Arrays.toString(plusOne.plusOne(new int[] {9, 9, 9, 9})));
        System.out.println("  one nine         " + java.util.Arrays.toString(plusOne.plusOne(new int[] {9})));
        System.out.println("Add Binary 67");
        AddBinary67 addBinary = new AddBinary67();
        System.out.println("  one one plus one        " + addBinary.addBinary("11", "1"));
        System.out.println("  one zero one zero plus one zero one one " + addBinary.addBinary("1010", "1011"));
        System.out.println("  zero plus zero          " + addBinary.addBinary("0", "0"));
    }
}
