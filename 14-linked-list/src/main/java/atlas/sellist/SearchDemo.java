package atlas.sellist;

import java.util.Arrays;
import java.util.Random;

public final class SearchDemo {
    private SearchDemo() {
    }

    public static void main(String[] args) {
        SearchList a = SearchList.of(3, 1, 4, 1, 5);
        System.out.println("list A " + Arrays.toString(a.toArray()) + " size=" + a.size());
        a.resetCounters();
        System.out.println("list A indexOf 4 -> " + a.indexOf(4) + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A indexOf 9 -> " + a.indexOf(9) + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A contains 1 -> " + a.contains(1) + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A count 1 -> " + a.count(1) + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A lastIndexOf 1 -> " + a.lastIndexOf(1) + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A indexOfFrom 2 1 -> " + a.indexOfFrom(2, 1) + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A minIndex -> " + a.minIndex() + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A maxIndex -> " + a.maxIndex() + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A sentinel indexOf 4 -> " + a.indexOfWithSentinel(4) + " steps=" + a.steps() + " compares=" + a.compares());
        a.resetCounters();
        System.out.println("list A sentinel indexOf 9 -> " + a.indexOfWithSentinel(9) + " steps=" + a.steps() + " compares=" + a.compares());
        SearchList b = SearchList.of(1, 2, 4, 7, 9);
        b.resetCounters();
        System.out.println("sorted B indexOfSorted 7 -> " + b.indexOfSorted(7) + " steps=" + b.steps() + " compares=" + b.compares());
        b.resetCounters();
        System.out.println("sorted B indexOfSorted 5 -> " + b.indexOfSorted(5) + " steps=" + b.steps() + " compares=" + b.compares());
        b.resetCounters();
        System.out.println("sorted B indexOfSorted 9 -> " + b.indexOfSorted(9) + " steps=" + b.steps() + " compares=" + b.compares());
        SearchList empty = new SearchList();
        empty.resetCounters();
        System.out.println("empty indexOf 1 -> " + empty.indexOf(1) + " steps=" + empty.steps() + " compares=" + empty.compares());
        empty.resetCounters();
        System.out.println("empty sentinel indexOf 1 -> " + empty.indexOfWithSentinel(1) + " steps=" + empty.steps() + " compares=" + empty.compares());
        System.out.println("oracle agreement=" + oracleAgreement());
        System.out.println("817 -> " + LinkedComponents817.numComponents(SearchList.of(0, 1, 2, 3).head(), new int[] {0, 1, 3})
                + " " + LinkedComponents817.numComponents(SearchList.of(0, 1, 2, 3, 4).head(), new int[] {0, 3, 1, 4}));
        System.out.println("1721 -> " + Arrays.toString(SelNodeArray.toArray(SwapNodes1721.swapNodes(SearchList.of(1, 2, 3, 4, 5).head(), 2)))
                + " " + Arrays.toString(SelNodeArray.toArray(SwapNodes1721.swapNodes(SearchList.of(7, 9, 6, 6, 7, 8, 3, 0, 9, 5).head(), 5))));
        System.out.println("2058 -> " + Arrays.toString(CriticalPoints2058.nodesBetweenCriticalPoints(SearchList.of(3, 1).head()))
                + " " + Arrays.toString(CriticalPoints2058.nodesBetweenCriticalPoints(SearchList.of(5, 3, 1, 2, 5, 1, 2).head()))
                + " " + Arrays.toString(CriticalPoints2058.nodesBetweenCriticalPoints(SearchList.of(1, 3, 2, 2, 3, 2, 2, 2, 7).head())));
    }

    private static int oracleAgreement() {
        Random random = new Random(1406);
        int families = 0;
        for (int family = 0; family < 5; family++) {
            SearchList list = new SearchList();
            SearchOracle oracle = new SearchOracle();
            for (int step = 0; step < 200; step++) {
                int value = random.nextInt(20);
                if (random.nextInt(3) > 0) {
                    list.addLast(value);
                    oracle.addLast(value);
                    continue;
                }
                int pick = random.nextInt(6);
                if (pick == 0) {
                    if (list.indexOf(value) != oracle.indexOf(value)) return -1;
                } else if (pick == 1) {
                    if (list.count(value) != oracle.count(value)) return -1;
                } else if (pick == 2) {
                    if (list.lastIndexOf(value) != oracle.lastIndexOf(value)) return -1;
                } else if (pick == 3) {
                    int start = list.size() == 0 ? 0 : random.nextInt(list.size() + 1);
                    if (list.indexOfFrom(start, value) != oracle.indexOfFrom(start, value)) return -1;
                } else if (pick == 4) {
                    if (list.minIndex() != oracle.minIndex() || list.maxIndex() != oracle.maxIndex()) return -1;
                } else {
                    int sentinel = list.indexOfWithSentinel(value);
                    if (sentinel != oracle.indexOf(value)) return -1;
                }
                if (!Arrays.equals(list.toArray(), oracle.toArray())) return -1;
                if (list.size() > 0 && list.tail().next != null) return -1;
            }
            families++;
        }
        return families;
    }
}
