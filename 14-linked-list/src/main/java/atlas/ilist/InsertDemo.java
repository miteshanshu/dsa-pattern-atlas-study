package atlas.ilist;

import java.util.Arrays;
import java.util.Random;

public final class InsertDemo {
    private InsertDemo() {
    }

    public static void main(String[] args) {
        InsertList a = InsertList.of(3, 1, 4);
        System.out.println("list A " + Arrays.toString(a.toArray()) + " size=" + a.size() + " writes=" + a.writes());
        a.resetCounters();
        a.addFirst(5);
        System.out.println("list A addFirst 5 -> " + Arrays.toString(a.toArray()) + " steps=" + a.steps() + " writes=" + a.writes());
        a.resetCounters();
        a.addLast(6);
        System.out.println("list A addLast 6 -> " + Arrays.toString(a.toArray()) + " steps=" + a.steps() + " writes=" + a.writes());
        a.resetCounters();
        a.addLastByWalk(8);
        System.out.println("list A addLastByWalk 8 -> " + Arrays.toString(a.toArray()) + " steps=" + a.steps() + " writes=" + a.writes());
        a.resetCounters();
        a.insertAt(2, 7);
        System.out.println("list A insertAt 2 7 -> " + Arrays.toString(a.toArray()) + " steps=" + a.steps() + " writes=" + a.writes());
        a.resetCounters();
        a.insertAfterValue(4, 2);
        System.out.println("list A insertAfterValue 4 2 -> " + Arrays.toString(a.toArray()) + " steps=" + a.steps() + " writes=" + a.writes());
        InsertList b = InsertList.of(1, 3, 4);
        b.resetCounters();
        b.insertSorted(2);
        System.out.println("sorted B insertSorted 2 -> " + Arrays.toString(b.toArray()) + " steps=" + b.steps() + " writes=" + b.writes());
        b.resetCounters();
        b.insertSorted(0);
        System.out.println("sorted B insertSorted 0 -> " + Arrays.toString(b.toArray()) + " steps=" + b.steps() + " writes=" + b.writes());
        b.resetCounters();
        b.insertSorted(9);
        System.out.println("sorted B insertSorted 9 -> " + Arrays.toString(b.toArray()) + " steps=" + b.steps() + " writes=" + b.writes());
        InsertList c = new InsertList();
        c.addFirst(4);
        System.out.println("empty C addFirst 4 -> " + Arrays.toString(c.toArray()) + " steps=" + c.steps() + " writes=" + c.writes());
        InsertList d = new InsertList();
        d.addLast(4);
        System.out.println("empty D addLast 4 -> " + Arrays.toString(d.toArray()) + " steps=" + d.steps() + " writes=" + d.writes());
        System.out.println("oracle agreement=" + oracleAgreement());
        System.out.println("1669 -> " + Arrays.toString(InsNodeArray.toArray(MergeInBetween1669.merge(InsertList.of(10, 1, 13, 6, 9, 5).head(), 3, 4, InsertList.of(1000000, 1000001, 1000002).head()))));
        System.out.println("1669b -> " + Arrays.toString(InsNodeArray.toArray(MergeInBetween1669.merge(InsertList.of(0, 1, 2, 3, 4, 5, 6).head(), 2, 5, InsertList.of(1000000, 1000001, 1000002, 1000003, 1000004).head()))));
        System.out.println("430 -> " + Arrays.toString(flattened()));
        Skiplist1206 skiplist = new Skiplist1206();
        StringBuilder answers = new StringBuilder();
        skiplist.add(1);
        skiplist.add(2);
        skiplist.add(3);
        answers.append(skiplist.search(0)).append(' ');
        skiplist.add(4);
        answers.append(skiplist.search(1)).append(' ');
        answers.append(skiplist.erase(0)).append(' ');
        answers.append(skiplist.erase(1)).append(' ');
        answers.append(skiplist.search(1));
        System.out.println("1206 -> " + answers);
    }

    private static int oracleAgreement() {
        Random random = new Random(1404);
        int families = 0;
        for (int family = 0; family < 5; family++) {
            InsertList list = new InsertList();
            InsertOracle oracle = new InsertOracle();
            for (int step = 0; step < 200; step++) {
                int value = random.nextInt(50);
                int pick = random.nextInt(4);
                if (pick == 0) {
                    list.addFirst(value);
                    oracle.addFirst(value);
                } else if (pick == 1) {
                    list.addLast(value);
                    oracle.addLast(value);
                } else if (pick == 2 && list.size() > 0) {
                    int index = random.nextInt(list.size() + 1);
                    list.insertAt(index, value);
                    oracle.insertAt(index, value);
                } else if (list.size() > 0) {
                    int[] current = list.toArray();
                    int target = current[random.nextInt(current.length)];
                    list.insertAfterValue(target, value);
                    oracle.insertAfterValue(target, value);
                }
                if (!Arrays.equals(list.toArray(), oracle.toArray())) return -1;
            }
            families++;
        }
        return families;
    }

    private static int[] flattened() {
        MultiNode one = new MultiNode(1);
        MultiNode two = new MultiNode(2);
        MultiNode three = new MultiNode(3);
        MultiNode four = new MultiNode(4);
        MultiNode five = new MultiNode(5);
        MultiNode six = new MultiNode(6);
        MultiNode seven = new MultiNode(7);
        MultiNode eight = new MultiNode(8);
        MultiNode nine = new MultiNode(9);
        MultiNode ten = new MultiNode(10);
        MultiNode eleven = new MultiNode(11);
        MultiNode twelve = new MultiNode(12);
        link(one, two);
        link(two, three);
        link(three, four);
        link(four, five);
        link(five, six);
        link(seven, eight);
        link(eight, nine);
        link(nine, ten);
        link(eleven, twelve);
        three.child = seven;
        eight.child = eleven;
        MultiNode head = Flatten430.flatten(one);
        int[] out = new int[12];
        int i = 0;
        for (MultiNode node = head; node != null && i < 12; node = node.next) out[i++] = node.value;
        return out;
    }

    private static void link(MultiNode left, MultiNode right) {
        left.next = right;
        right.prev = left;
    }
}
