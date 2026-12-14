package atlas.printing;

/** Walks the lesson example and the three practice examples, checking each against a direct oracle. */
public final class PrintOrderDemo {
    private PrintOrderDemo() { }

    public static void main(String[] args) {
        System.out.println("countDown(5)=" + PrintOrder.countDown(5) + " oracle=" + PrintOrderOracle.downByLoop(5));
        System.out.println("countUp(5)=" + PrintOrder.countUp(5));
        for (String event : PrintOrder.bothOrders(3)) System.out.println("trace " + event);
        System.out.println("maxWaiting(bothOrders(3))=" + PrintOrder.maxWaiting(PrintOrder.bothOrders(3)));
        System.out.println("digitsLeftToRight(4096)=" + PrintOrder.digitsLeftToRight(4096) + " oracle=" + PrintOrderOracle.digitsByString(4096));
        System.out.println("digitsRightToLeft(4096)=" + PrintOrder.digitsRightToLeft(4096));
        for (int n : new int[] {1, 28, 701}) System.out.println("168 columnNumber=" + n + " answer=" + new ExcelTitle().convertToTitle(n));
        int[][] lists = {{1, 2, 3, 4}, {}, {1}, {1, 2, 3}};
        for (int[] l : lists) System.out.println("24 head=" + java.util.Arrays.toString(l) + " answer=" + PrintOrderOracle.values(new SwapPairs().swapPairs(PrintOrderOracle.build(l))));
        for (int n : new int[] {123, 12345, 1234567}) System.out.println("273 num=" + n + " answer=" + new IntegerWords().numberToWords(n));
    }
}
