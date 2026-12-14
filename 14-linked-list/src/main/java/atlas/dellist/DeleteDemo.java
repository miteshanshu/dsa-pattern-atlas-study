package atlas.dellist;

import java.util.Arrays;
import java.util.Random;

public final class DeleteDemo {
    private DeleteDemo() {
    }

    public static void main(String[] args) {
        DeleteList a = DeleteList.of(3, 1, 4, 1, 5);
        System.out.println("list A " + Arrays.toString(a.toArray()) + " size=" + a.size() + " writes=" + a.writes());
        a.resetCounters();
        a.removeFirst();
        System.out.println("list A removeFirst -> " + Arrays.toString(a.toArray()) + " steps=" + a.steps() + " writes=" + a.writes());
        a.resetCounters();
        a.removeValue(4);
        System.out.println("list A removeValue 4 -> " + Arrays.toString(a.toArray()) + " steps=" + a.steps() + " writes=" + a.writes());
        a.resetCounters();
        a.removeAll(1);
        System.out.println("list A removeAll 1 -> " + Arrays.toString(a.toArray()) + " steps=" + a.steps() + " writes=" + a.writes() + " saves=" + a.saves());
        DeleteList b = DeleteList.of(3, 1, 4, 1, 5);
        b.resetCounters();
        b.removeAt(0);
        System.out.println("list B removeAt 0 -> " + Arrays.toString(b.toArray()) + " steps=" + b.steps() + " writes=" + b.writes());
        b.resetCounters();
        b.removeAt(3);
        System.out.println("list B removeAt 3 -> " + Arrays.toString(b.toArray()) + " steps=" + b.steps() + " writes=" + b.writes());
        DeleteList c = DeleteList.of(1, 1, 2, 3, 3, 3);
        c.resetCounters();
        int removed = c.removeDuplicates();
        System.out.println("list C removeDuplicates -> " + Arrays.toString(c.toArray()) + " removed=" + removed + " steps=" + c.steps() + " writes=" + c.writes());
        DeleteList d = new DeleteList();
        d.resetCounters();
        System.out.println("empty D removeValue 1 -> " + d.removeValue(1) + " steps=" + d.steps() + " writes=" + d.writes());
        System.out.println("oracle agreement=" + oracleAgreement());
        System.out.println("3217 -> " + Arrays.toString(DelNodeArray.toArray(DeleteNodes3217.removeNodes(DeleteList.of(1, 2, 3, 4, 5).head(), new int[] {1, 2, 3})))
                + " " + Arrays.toString(DelNodeArray.toArray(DeleteNodes3217.removeNodes(DeleteList.of(1, 2, 1, 2, 1, 2).head(), new int[] {1})))
                + " " + Arrays.toString(DelNodeArray.toArray(DeleteNodes3217.removeNodes(DeleteList.of(1, 2, 3, 4).head(), new int[] {5}))));
        System.out.println("1171 -> " + Arrays.toString(DelNodeArray.toArray(RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(1, 2, -3, 3, 1).head())))
                + " " + Arrays.toString(DelNodeArray.toArray(RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(1, 2, 3, -3, 4).head())))
                + " " + Arrays.toString(DelNodeArray.toArray(RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(1, 2, 3, -3, -2).head()))));
        System.out.println("19 -> " + Arrays.toString(DelNodeArray.toArray(RemoveNth19.removeNthFromEnd(DeleteList.of(1, 2, 3, 4, 5).head(), 2)))
                + " " + Arrays.toString(DelNodeArray.toArray(RemoveNth19.removeNthFromEnd(DeleteList.of(1).head(), 1)))
                + " " + Arrays.toString(DelNodeArray.toArray(RemoveNth19.removeNthFromEnd(DeleteList.of(1, 2).head(), 1))));
    }

    private static int oracleAgreement() {
        Random random = new Random(1405);
        int families = 0;
        for (int family = 0; family < 5; family++) {
            DeleteList list = new DeleteList();
            DeleteOracle oracle = new DeleteOracle();
            for (int step = 0; step < 200; step++) {
                int value = random.nextInt(20);
                int pick = random.nextInt(4);
                if (pick == 0) {
                    list.addLast(value);
                    oracle.addLast(value);
                } else if (pick == 1 && list.size() > 0) {
                    if (list.removeValue(value) != oracle.removeValue(value)) return -1;
                } else if (pick == 2) {
                    if (list.removeAll(value) != oracle.removeAll(value)) return -1;
                } else if (list.size() > 0) {
                    int index = random.nextInt(list.size());
                    if (list.removeAt(index) != oracle.removeAt(index)) return -1;
                }
                if (!Arrays.equals(list.toArray(), oracle.toArray())) return -1;
                if (list.size() > 0 && list.tail().value != list.toArray()[list.size() - 1]) return -1;
            }
            families++;
        }
        return families;
    }
}
