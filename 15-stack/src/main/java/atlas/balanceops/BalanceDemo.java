package atlas.balanceops;

/** Prints the two routes on five strings and the official examples of the two problems. */
public final class BalanceDemo {
    private BalanceDemo() {
    }

    public static String[] lesson() {
        return new String[] {")(", "))((", "())", "(((", "()"};
    }

    public static void main(String[] args) {
        System.out.println("string  counter  stack  before  after  reads  pushes  pops  lowest");
        for (String s : lesson()) {
            BalanceResult counter = BalanceCounter.count(s);
            BalanceResult stack = BalanceStack.count(s);
            System.out.println(s + "  " + counter.additions() + "  " + stack.additions() + "  " + counter.before()
                    + "  " + counter.after() + "  " + counter.reads() + "  " + stack.pushes() + "  " + stack.pops()
                    + "  " + counter.lowestBalance());
        }
        System.out.println("1541 \"(()))\" gives " + Q1541.minInsertions("(()))")
                + ", \"())\" gives " + Q1541.minInsertions("())")
                + ", \"))())(\" gives " + Q1541.minInsertions("))())("));
        System.out.println("1963 \"][][\" gives " + Q1963.minSwaps("][][")
                + ", \"]]][[[\" gives " + Q1963.minSwaps("]]][[[")
                + ", \"[]\" gives " + Q1963.minSwaps("[]"));
    }
}
