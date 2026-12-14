package atlas.clone;

/** Prints the clone lesson's numbers and the official examples of its two problems. */
public final class CloneDemo {
    private CloneDemo() {
    }

    /** The lesson chain: five nodes, random links to the first, the fifth, the third and the first. */
    public static RandomNode lesson() {
        return RandomList.of(new int[] {7, 13, 11, 10, 1}, new int[] {-1, 0, 4, 2, 0});
    }

    public static void main(String[] args) {
        System.out.println("five nodes, four random links");
        System.out.println("original shape      " + RandomList.shape(lesson()));

        CloneRoutes routes = new CloneRoutes();
        RandomNode byMap = routes.withMap(lesson());
        System.out.println("map route           shape " + RandomList.shape(byMap) + " passes " + routes.passes()
                + " writes " + routes.writes() + " remembered " + routes.remembered());

        RandomNode woven = routes.byInterleaving(lesson());
        System.out.println("interleaving route  shape " + RandomList.shape(woven) + " passes " + routes.passes()
                + " writes " + routes.writes() + " remembered " + routes.remembered());

        RandomNode scanned = routes.byScan(lesson());
        System.out.println("scan route          shape " + RandomList.shape(scanned) + " passes " + routes.passes()
                + " writes " + routes.writes() + " remembered " + routes.remembered());

        System.out.println("copy nodes are new  " + RandomList.disjoint(lesson(), byMap));
        System.out.println("randoms stay inside " + RandomList.randomsInside(byMap));
        System.out.println("single node         " + RandomList.shape(routes.withMap(RandomList.of(new int[] {9}, new int[] {0}))));
        System.out.println("empty chain         " + RandomList.shape(routes.withMap(null)));

        RemoveElements203 remove = new RemoveElements203();
        System.out.println("Remove elements 203");
        System.out.println("  one two six three four five six without six   "
                + text(remove.removeElements(chain(1, 2, 6, 3, 4, 5, 6), 6)));
        System.out.println("  empty chain                                   " + text(remove.removeElements(null, 1)));
        System.out.println("  seven sevens without seven                    "
                + text(remove.removeElements(chain(7, 7, 7, 7, 7, 7, 7), 7)));

        ListInTree1367 finder = new ListInTree1367();
        TreeNode root = new TreeNode(1,
                new TreeNode(4, null, new TreeNode(2, new TreeNode(1), null)),
                new TreeNode(4, new TreeNode(2, new TreeNode(6), new TreeNode(8, new TreeNode(1), new TreeNode(3))), null));
        System.out.println("Linked list in binary tree 1367");
        System.out.println("  four two eight                       " + finder.isSubPath(chain(4, 2, 8), root));
        System.out.println("  one four two six                     " + finder.isSubPath(chain(1, 4, 2, 6), root));
        System.out.println("  one four two six eight               " + finder.isSubPath(chain(1, 4, 2, 6, 8), root));
    }

    private static ListNode chain(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
        }
        return head;
    }

    private static String text(ListNode head) {
        StringBuilder out = new StringBuilder();
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(walk.value);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }
}
