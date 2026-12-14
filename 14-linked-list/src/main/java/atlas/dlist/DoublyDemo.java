package atlas.dlist;

/** Runs the lesson calls on the doubly linked list and the three practice designs. */
public final class DoublyDemo {

    public static void main(String[] args) {
        DoublyList a = DoublyList.of(3, 1, 4);
        System.out.println("list A " + a + " size=" + a.walkSize() + " steps=" + a.steps());
        a.resetCounters();
        System.out.println("list A forward sum=" + a.sumForward() + " steps=" + a.steps());
        a.resetCounters();
        System.out.println("list A backward sum=" + a.sumBackward() + " steps=" + a.steps());
        a.resetCounters();
        a.addFirst(9);
        System.out.println("list A addFirst 9 -> " + a + " writes=" + a.writes());
        a.resetCounters();
        a.addLast(6);
        System.out.println("list A addLast 6 -> " + a + " writes=" + a.writes());
        a.resetCounters();
        a.insertAfter(a.head(), 8);
        System.out.println("list A insertAfter head 8 -> " + a + " saves=" + a.saves() + " writes=" + a.writes());
        a.resetCounters();
        DoublyNode last = a.tail();
        a.removeNode(last);
        System.out.println("list A removeNode tail -> " + a + " saves=" + a.saves() + " writes=" + a.writes());
        a.resetCounters();
        a.moveToFront(a.tail());
        System.out.println("list A moveToFront 4 -> " + a + " saves=" + a.saves() + " writes=" + a.writes());
        a.resetCounters();
        a.moveToFront(a.head());
        System.out.println("list A moveToFront head -> " + a + " steps=" + a.steps() + " writes=" + a.writes());

        DoublyList b = DoublyList.of(7);
        b.resetCounters();
        b.removeNode(b.head());
        System.out.println("list B single node remove -> " + b + " writes=" + b.writes());

        DoublyList c = DoublyList.of();
        c.resetCounters();
        c.addFirst(1);
        System.out.println("list C empty addFirst 1 -> " + c + " writes=" + c.writes());

        System.out.println("links ok=" + (a.linksOk() && b.linksOk() && c.linksOk()));
        System.out.println("oracle agreement=" + DoublyOracle.agree());
        System.out.println("146 -> " + LruCache146.demo());
        System.out.println("1472 -> " + BrowserHistory1472.demo());
        System.out.println("460 -> " + LfuCache460.demo());
    }
}
