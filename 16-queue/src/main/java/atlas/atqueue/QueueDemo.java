package atlas.atqueue;

/** Prints the lesson queue in both forms, the front middle back queue and the senate vote. */
public final class QueueDemo {
    private QueueDemo() {}

    public static void main(String[] args) {
        ArrayQueue array = new ArrayQueue(2);
        NodeQueue chain = new NodeQueue();
        QueueOracle oracle = new QueueOracle();
        int[] lesson = {4, 8, 15};
        for (int value : lesson) {
            array.offer(value);
            chain.offer(value);
            oracle.offer(value);
        }
        System.out.println("lesson  offer 4, 8, 15");
        System.out.println("peek    " + array.peek() + " " + chain.peek() + " " + oracle.peek());
        System.out.println("poll    " + array.poll() + " " + chain.poll() + " " + oracle.poll());
        array.offer(16);
        chain.offer(16);
        oracle.offer(16);
        System.out.println("offer 16 " + array.peek() + " " + chain.peek() + " " + oracle.peek());
        System.out.println("counts  " + array.stats());
        System.out.println("counts  " + chain.stats());
        System.out.println("array   capacity " + array.capacity() + " size " + array.size());
        Q1670 q = new Q1670();
        q.pushFront(1);
        q.pushBack(2);
        q.pushMiddle(3);
        q.pushMiddle(4);
        System.out.println("1670    " + q.popFront() + " " + q.popMiddle() + " " + q.popMiddle() + " " + q.popBack() + " " + q.popFront());
        Q649 senate = new Q649();
        System.out.println("649 RD  " + senate.predictPartyVictory("RD"));
        System.out.println("649 RDD " + senate.predictPartyVictory("RDD"));
    }
}
