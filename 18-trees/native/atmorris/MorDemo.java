package atlas.atmorris;

/** The 18.27 lesson: an inorder read with no stack, and the two problems. */
public final class MorDemo {

    private MorDemo() {
    }

    public static void main(String[] args) {
        Morris walk = new Morris();
        MorNode seven = MorTree.of(4);
        System.out.println("lesson: seven-node tree " + java.util.Arrays.toString(walk.inorder(seven))
                + " threads " + walk.threads() + " unthreads " + walk.unthreads() + " steps " + walk.steps());
        String before = Morris.shape(seven);
        walk.inorder(seven);
        System.out.println("lesson: the tree is unchanged " + before.equals(Morris.shape(seven)));
        MorNode chain = Morris.searchTree(new int[] {1, 2, 3, 4, 5, 6, 7});
        System.out.println("lesson: right chain " + java.util.Arrays.toString(walk.inorder(chain))
                + " threads " + walk.threads() + " steps " + walk.steps());
        MorNode leftChain = Morris.fromSlots(new Integer[] {3, 2, null, 1, null});
        System.out.println("lesson: left chain " + java.util.Arrays.toString(walk.inorder(leftChain))
                + " threads " + walk.threads() + " steps " + walk.steps());
        System.out.println("lesson: single node " + java.util.Arrays.toString(walk.inorder(new MorNode(9)))
                + " threads " + walk.threads() + " steps " + walk.steps());
        System.out.println("lesson: empty tree length " + walk.inorder(null).length);
        System.out.println("501 first -> " + java.util.Arrays.toString(Q501.findMode(
                Morris.fromSlots(new Integer[] {1, null, 2, null, null, 2, null}))));
        System.out.println("501 second -> " + java.util.Arrays.toString(Q501.findMode(new MorNode(0))));
        System.out.println("230 first -> " + Q230.kthSmallest(MorTree.of(3), 1));
        System.out.println("230 second -> " + Q230.kthSmallest(MorTree.of(5), 3));
    }
}
