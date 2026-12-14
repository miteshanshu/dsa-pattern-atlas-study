package atlas.lrucache;

import java.util.Arrays;

/** Prints the least recently used lesson's numbers and the official examples of its two problems. */
public final class LruDemo {
    private LruDemo() {
    }

    /** The lesson script: a cache of two entries, four puts and four reads, two of which miss. */
    public static int[][] lesson() {
        return new int[][] {
            {1, 1, 1}, {1, 2, 2}, {0, 1}, {1, 3, 3}, {0, 2}, {1, 4, 4}, {0, 1}, {0, 3}, {0, 4}
        };
    }

    /** A longer fixed script over sixteen keys, used to watch each route's work grow with the capacity. */
    public static int[][] scaling(int operations) {
        int[][] ops = new int[operations][];
        for (int i = 0; i < operations; i++) {
            if (i % 4 == 0) {
                ops[i] = new int[] {1, (i / 4) % 16, i};
            } else {
                ops[i] = new int[] {0, (i * 7) % 16};
            }
        }
        return ops;
    }

    public static void main(String[] args) {
        LruCache cache = new LruCache(2);
        System.out.println("capacity two");
        for (int[] op : lesson()) {
            if (op[0] == 0) {
                System.out.println("get " + op[1] + "  answers " + cache.get(op[1]) + "  order " + cache.orderText());
            } else {
                cache.put(op[1], op[2]);
                System.out.println("put " + op[1] + " " + op[2] + "  order " + cache.orderText());
            }
        }
        System.out.println("answers " + Arrays.toString(LruOracle.answers(2, lesson())));
        System.out.println("sane " + cache.isSane() + " size " + cache.size());

        LruRoutes routes = new LruRoutes();
        int[] twoWay = routes.twoWay(2, lesson());
        System.out.println("map and two way     answers " + Arrays.toString(twoWay) + " hash lookups " + routes.hashLookups()
                + " pointer writes " + routes.pointerWrites() + " comparisons " + routes.comparisons()
                + " remembered " + routes.remembered());
        int[] scanArray = routes.scanArray(2, lesson());
        System.out.println("map and array       answers " + Arrays.toString(scanArray) + " hash lookups " + routes.hashLookups()
                + " pointer writes " + routes.pointerWrites() + " comparisons " + routes.comparisons()
                + " remembered " + routes.remembered());
        int[] oneWay = routes.oneWay(2, lesson());
        System.out.println("map and one way     answers " + Arrays.toString(oneWay) + " hash lookups " + routes.hashLookups()
                + " pointer writes " + routes.pointerWrites() + " comparisons " + routes.comparisons()
                + " remembered " + routes.remembered());

        LruCache single = new LruCache(1);
        single.put(5, 50);
        single.put(6, 60);
        System.out.println("capacity one        get 5 " + single.get(5) + " get 6 " + single.get(6) + " order " + single.orderText());

        int[][] long_script = scaling(200);
        for (int capacity : new int[] {4, 8, 16}) {
            int[] answers = LruOracle.answers(capacity, long_script);
            LruRoutes watch = new LruRoutes();
            int[] two = watch.twoWay(capacity, long_script);
            String twoLine = "hash lookups " + watch.hashLookups() + " pointer writes " + watch.pointerWrites()
                    + " comparisons " + watch.comparisons() + " remembered " + watch.remembered();
            int[] array = watch.scanArray(capacity, long_script);
            String arrayLine = "hash lookups " + watch.hashLookups() + " pointer writes " + watch.pointerWrites()
                    + " comparisons " + watch.comparisons() + " remembered " + watch.remembered();
            int[] one = watch.oneWay(capacity, long_script);
            String oneLine = "hash lookups " + watch.hashLookups() + " pointer writes " + watch.pointerWrites()
                    + " comparisons " + watch.comparisons() + " remembered " + watch.remembered();
            System.out.println("capacity " + capacity + " two way   " + twoLine + " agrees " + Arrays.equals(two, answers));
            System.out.println("capacity " + capacity + " array     " + arrayLine + " agrees " + Arrays.equals(array, answers));
            System.out.println("capacity " + capacity + " one way   " + oneLine + " agrees " + Arrays.equals(one, answers));
        }

        Q1797 manager = new Q1797(5);
        manager.renew("aaa", 1);
        manager.generate("aaa", 2);
        int first = manager.countUnexpiredTokens(6);
        manager.generate("bbb", 7);
        manager.renew("aaa", 8);
        manager.renew("bbb", 10);
        int second = manager.countUnexpiredTokens(15);
        System.out.println("1797                count at six " + first + " count at fifteen " + second);

        Q2353 ratings = new Q2353(
                new String[] {"kimchi", "miso", "sushi", "moussaka", "ramen", "bulgogi"},
                new String[] {"korean", "japanese", "japanese", "greek", "japanese", "korean"},
                new int[] {9, 12, 8, 15, 14, 7});
        StringBuilder answers = new StringBuilder();
        answers.append(ratings.highestRated("korean")).append(' ');
        answers.append(ratings.highestRated("japanese")).append(' ');
        ratings.changeRating("sushi", 16);
        answers.append(ratings.highestRated("japanese")).append(' ');
        ratings.changeRating("ramen", 16);
        answers.append(ratings.highestRated("japanese"));
        System.out.println("2353                " + answers);
    }
}
