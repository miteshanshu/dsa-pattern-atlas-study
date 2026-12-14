package atlas.atbst;

import java.util.Arrays;

/** Prints the fifth row's counters: what each edge costs and what the two ends are. */
public final class ExtremeDemo {

    private ExtremeDemo() {
    }

    public static void main(String[] args) {
        BstExtreme extreme = new BstExtreme();
        BstNode lesson = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        extreme.reset();
        System.out.println("lesson smallest " + extreme.smallest(lesson) + " steps " + extreme.steps());
        extreme.reset();
        System.out.println("lesson largest " + extreme.largest(lesson) + " steps " + extreme.steps());
        System.out.println("lesson left edge " + Arrays.toString(extreme.leftEdge(lesson)));
        System.out.println("lesson right edge " + Arrays.toString(extreme.rightEdge(lesson)));
        System.out.println("lesson both " + extreme.both(lesson));
        extreme.reset();
        System.out.println("recursive smallest " + extreme.smallestRecursive(lesson) + " steps " + extreme.steps());
        extreme.reset();
        System.out.println("recursive largest " + extreme.largestRecursive(lesson) + " steps " + extreme.steps());

        BstNode chain = new BstInsert().build(new int[] {1, 2, 3, 4, 5, 6, 7});
        extreme.reset();
        System.out.println("chain smallest " + extreme.smallest(chain) + " steps " + extreme.steps());
        extreme.reset();
        System.out.println("chain largest " + extreme.largest(chain) + " steps " + extreme.steps());

        BstNode rootIsMin = new BstInsert().build(new int[] {1, 2, 3});
        extreme.reset();
        System.out.println("root is smallest " + extreme.smallest(rootIsMin) + " steps " + extreme.steps());
        System.out.println("empty smallest " + throwsOnEmpty(extreme));

        System.out.println("671 first " + Q671.findSecondMinimumValue(BstNode.fromQueue(new Integer[] {2, 2, 5, null, null, 5, 7})));
        System.out.println("671 second " + Q671.findSecondMinimumValue(BstNode.fromQueue(new Integer[] {2, 2, 2})));
        System.out.println("654 first " + Arrays.toString(BstNode.toQueue(Q654.constructMaximumBinaryTree(new int[] {3, 2, 1, 6, 0, 5}))));
        System.out.println("654 second " + Arrays.toString(BstNode.toQueue(Q654.constructMaximumBinaryTree(new int[] {3, 2, 1}))));
        System.out.println("654 empty " + Arrays.toString(BstNode.toQueue(Q654.constructMaximumBinaryTree(new int[] {}))));
    }

    private static String throwsOnEmpty(BstExtreme extreme) {
        try {
            extreme.smallest(null);
            return "no";
        } catch (IllegalStateException expected) {
            return "refused";
        }
    }
}
