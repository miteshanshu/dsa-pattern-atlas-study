package atlas.clist;

/** Runs the lesson calls on the circular list and the three practice designs. */
public final class CircularDemo {

    public static void main(String[] args) {
        CircularList a = CircularList.of(3, 1, 4);
        System.out.println("circle A " + a + " size=" + a.walkSize() + " steps=" + a.steps());
        a.resetCounters();
        System.out.println("circle A sum=" + a.sum() + " steps=" + a.steps());
        a.resetCounters();
        CircularNode tail = a.head();
        while (tail.next != a.head()) {
            tail = tail.next;
        }
        a.insertAfter(tail, 6);
        System.out.println("circle A insertAfter tail 6 -> " + a + " writes=" + a.writes());
        a.resetCounters();
        a.removeAfter(a.head());
        System.out.println("circle A removeAfter head -> " + a + " writes=" + a.writes());
        a.resetCounters();
        a.rotate(2);
        System.out.println("circle A rotate 2 -> " + a + " steps=" + a.steps() + " writes=" + a.writes());

        CircularList b = CircularList.of(7);
        b.resetCounters();
        b.rotate(5);
        System.out.println("circle B single node rotate 5 -> " + b + " steps=" + b.steps() + " writes=" + b.writes());

        CircularList c = CircularList.of();
        c.resetCounters();
        System.out.println("circle C empty sum=" + c.sum() + " steps=" + c.steps());

        System.out.println("links circular=" + (a.isCircular() && b.isCircular() && c.isCircular()));
        System.out.println("oracle agreement=" + CircularOracle.agree());
        System.out.println("61 -> " + RotateList61.demo());
        System.out.println("457 -> " + CircularArrayLoop457.demo());
        System.out.println("725 -> " + SplitList725.demo());
        int[] order = CircularList.josephus(5, 2);
        StringBuilder line = new StringBuilder();
        for (int index = 0; index < order.length - 1; index++) {
            line.append(order[index]).append(' ');
        }
        System.out.println("josephus 5 2 -> " + line.toString().trim() + " survivor " + order[order.length - 1]);
    }
}
