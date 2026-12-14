package atlas.atbst;

/** Prints the fourteenth row's lesson counters and both practice problems. */
public final class IteratorDemo {

    private IteratorDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        BstNode lesson = BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
        BstIterator it = new BstIterator(lesson);
        System.out.println("lesson first pending " + it.pending() + " pushes " + it.pushes());
        while (it.hasNext()) {
            int value = it.next();
            System.out.println("lesson next " + value + " pushes " + it.pushes() + " pops " + it.pops()
                    + " pending " + it.pending());
        }
        BstIterator.Eager eager = new BstIterator.Eager(lesson);
        System.out.println("eager reads " + eager.reads() + " first " + eager.next());
        BstIterator empty = new BstIterator(null);
        System.out.println("empty hasNext " + empty.hasNext() + " pushes " + empty.pushes());
        BstNode chain = BstEngine.of(1, 2, 3, 4, 5, 6, 7).root();
        BstIterator chained = new BstIterator(chain);
        System.out.println("chain first pending " + chained.pending() + " first " + chained.next()
                + " pending after " + chained.pending());

        Q173 q173 = new Q173(lesson);
        System.out.println("173 first " + q173.next() + " second " + q173.next() + " hasNext " + q173.hasNext());
        Q284 q284 = new Q284(java.util.List.of(1, 2, 3).iterator());
        System.out.println("284 peek " + q284.peek() + " next " + q284.next() + " peek " + q284.peek()
                + " next " + q284.next() + " hasNext " + q284.hasNext() + " next " + q284.next()
                + " hasNext " + q284.hasNext());
    }
}
