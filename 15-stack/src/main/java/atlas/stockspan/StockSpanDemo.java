package atlas.stockspan;

import java.util.Arrays;

/** Prints the lesson prices on both routes, the three edge shapes and the official examples of both problems. */
public final class StockSpanDemo {
    private StockSpanDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {100, 80, 60, 70, 60, 75, 85};
        System.out.println("lesson " + Arrays.toString(lesson));
        SpanResult scan = StockSpan.brute(lesson);
        System.out.println("brute  " + Arrays.toString(scan.spans()) + " reads " + scan.reads());
        SpanResult stack = StockSpan.stack(lesson);
        System.out.println("stack  " + Arrays.toString(stack.spans())
                + " pushes " + stack.pushes() + " pops " + stack.pops() + " waiting " + stack.waiting()
                + " total " + stack.total());
        int[] rising = {10, 20, 30, 40, 50};
        SpanResult up = StockSpan.stack(rising);
        System.out.println("rising " + Arrays.toString(rising) + " brute " + Arrays.toString(StockSpan.brute(rising).spans())
                + " stack " + Arrays.toString(up.spans()) + " pops " + up.pops());
        int[] falling = {50, 40, 30, 20, 10};
        SpanResult down = StockSpan.stack(falling);
        System.out.println("falling " + Arrays.toString(falling) + " brute " + Arrays.toString(StockSpan.brute(falling).spans())
                + " stack " + Arrays.toString(down.spans()) + " pops " + down.pops());
        int[] equal = {30, 30, 30};
        SpanResult flat = StockSpan.stack(equal);
        System.out.println("equal " + Arrays.toString(equal) + " stack " + Arrays.toString(flat.spans())
                + " pops " + flat.pops());
        System.out.println("2444 first gives " + Q2444.countSubarrays(new int[] {1, 3, 5, 2, 7, 5}, 1, 5)
                + ", second gives " + Q2444.countSubarrays(new int[] {1, 1, 1, 1}, 1, 1));
        System.out.println("2375 first gives " + Q2375.smallestNumber("IIIDIDDD")
                + ", second gives " + Q2375.smallestNumber("DDD"));
    }
}
