package atlas.stack;

import java.util.Arrays;

/** Prints the stack lesson's numbers and the official examples of its two problems. */
public final class StackDemo {
    private StackDemo() {
    }

    /** The lesson script: three pushes, a pop, a peek and one more push. */
    public static int[] lesson() {
        return new int[] {3, 4, 5, 0, -1, 6};
    }

    /** A longer script: a hundred pushes and a hundred pops. */
    public static int[] longScript() {
        int[] ops = new int[200];
        for (int i = 0; i < 100; i++) {
            ops[i] = i + 1;
        }
        return ops;
    }

    public static void main(String[] args) {
        ArrayStack array = new ArrayStack(2);
        System.out.println("array stack, capacity two");
        for (int op : lesson()) {
            if (op > 0) {
                array.push(op);
                System.out.println("push " + op + "  contents " + array.contents() + "  capacity " + array.capacity());
            } else if (op == 0) {
                System.out.println("pop   " + array.pop() + "  contents " + array.contents());
            } else {
                System.out.println("peek  " + array.peek() + "  contents " + array.contents());
            }
        }
        System.out.println("array writes " + array.writes() + " copies " + array.copies() + " grows " + array.grows() + " size " + array.size());

        NodeStack linked = new NodeStack();
        System.out.println("linked stack");
        for (int op : lesson()) {
            if (op > 0) {
                linked.push(op);
                System.out.println("push " + op + "  contents " + linked.contents());
            } else if (op == 0) {
                System.out.println("pop   " + linked.pop() + "  contents " + linked.contents());
            } else {
                System.out.println("peek  " + linked.peek() + "  contents " + linked.contents());
            }
        }
        System.out.println("linked writes " + linked.writes() + " nodes " + linked.nodes() + " size " + linked.size());

        StackRoutes routes = new StackRoutes();
        int[] answers = routes.array(2, lesson());
        System.out.println("array answers  " + Arrays.toString(answers) + " writes " + routes.writes() + " copies " + routes.copies()
                + " grows " + routes.grows() + " remembered " + routes.remembered());
        int[] linkedAnswers = routes.linked(lesson());
        System.out.println("linked answers " + Arrays.toString(linkedAnswers) + " writes " + routes.writes()
                + " remembered " + routes.remembered());

        int[] longOps = longScript();
        int[] longArray = routes.array(2, longOps);
        System.out.println("hundred pushes and pops, array  writes " + routes.writes() + " copies " + routes.copies()
                + " grows " + routes.grows() + " remembered " + routes.remembered() + " answers " + longArray.length);
        int[] longLinked = routes.linked(longOps);
        System.out.println("hundred pushes and pops, linked writes " + routes.writes() + " remembered " + routes.remembered()
                + " answers " + longLinked.length);

        System.out.println("1441 " + Q1441.buildArray(new int[] {1, 3}, 3) + " replay " + Q1441.replay(Q1441.buildArray(new int[] {1, 3}, 3)));
        System.out.println("1441 " + Q1441.buildArray(new int[] {1, 2, 3}, 3));
        System.out.println("1441 " + Q1441.buildArray(new int[] {1, 2}, 4));
        System.out.println("71 " + Q71.simplifyPath("/home/"));
        System.out.println("71 " + Q71.simplifyPath("/home//foo/"));
        System.out.println("71 " + Q71.simplifyPath("/home/user/Documents/../Pictures"));
        System.out.println("71 " + Q71.simplifyPath("/../"));
        System.out.println("71 " + Q71.simplifyPath("/.../a/../b/c/../d/./"));
    }
}
