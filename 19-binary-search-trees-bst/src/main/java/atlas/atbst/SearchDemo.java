package atlas.atbst;

import java.util.Arrays;

/** Prints the second row's counters: the path of a search and the order of a walk. */
public final class SearchDemo {

    private SearchDemo() {
    }

    public static void main(String[] args) {
        BstEngine lesson = BstEngine.of(50, 30, 70, 20, 40, 60, 80);
        BstSearch search = new BstSearch();
        System.out.println("lesson order " + Arrays.toString(lesson.inorder()));
        search.reset();
        BstNode hit = search.find(lesson.root(), 40);
        System.out.println("find 40 " + (hit == null ? "none" : hit.value) + " path " + Arrays.toString(search.pathTo(lesson.root(), 40)) + " steps " + search.steps());
        search.reset();
        BstNode miss = search.find(lesson.root(), 45);
        System.out.println("find 45 " + (miss == null ? "none" : miss.value) + " path " + Arrays.toString(search.pathTo(lesson.root(), 45)) + " steps " + search.steps());
        search.reset();
        BstNode rootHit = search.find(lesson.root(), 50);
        System.out.println("find 50 " + (rootHit == null ? "none" : rootHit.value) + " steps " + search.steps());
        search.reset();
        BstNode deep = search.find(lesson.root(), 20);
        System.out.println("find 20 " + (deep == null ? "none" : deep.value) + " path " + Arrays.toString(search.pathTo(lesson.root(), 20)) + " steps " + search.steps());
        search.reset();
        BstNode rec = search.findRecursive(lesson.root(), 60);
        System.out.println("recursive 60 " + (rec == null ? "none" : rec.value) + " steps " + search.steps());
        search.reset();
        System.out.println("less than 50 " + search.countLess(lesson.root(), 50) + " visits " + search.visits());
        search.reset();
        System.out.println("range 35 to 65 " + Arrays.toString(search.inRange(lesson.root(), 35, 65)) + " visits " + search.visits());
        search.reset();
        System.out.println("range 20 to 80 " + Arrays.toString(search.inRange(lesson.root(), 20, 80)) + " visits " + search.visits());
        search.reset();
        System.out.println("range 45 to 45 " + Arrays.toString(search.inRange(lesson.root(), 45, 45)) + " visits " + search.visits());

        BstEngine left = BstEngine.of(50, 30, 70);
        BstEngine right = BstEngine.of(40, 60, 80);
        System.out.println("merge orders " + Arrays.toString(BstSearch.merge(left.root(), right.root())));
        System.out.println("merge empty " + Arrays.toString(BstSearch.merge(null, null)));

        System.out.println("700 first " + Arrays.toString(BstNode.toQueue(Q700.searchBST(BstNode.fromQueue(new Integer[] {4, 2, 7, 1, 3}), 2))));
        System.out.println("700 second " + Arrays.toString(BstNode.toQueue(Q700.searchBST(BstNode.fromQueue(new Integer[] {4, 2, 7, 1, 3}), 5))));
        System.out.println("1305 first " + Q1305.getAllElements(BstNode.fromQueue(new Integer[] {2, 1, 4}), BstNode.fromQueue(new Integer[] {1, 0, 3})));
        System.out.println("1305 second " + Q1305.getAllElements(BstNode.fromQueue(new Integer[] {1, null, 8}), BstNode.fromQueue(new Integer[] {8, 1})));
        System.out.println("1305 empty " + Q1305.getAllElements(null, null));
        System.out.println("1305 one side " + Q1305.getAllElements(BstNode.fromQueue(new Integer[] {2}), null));
    }
}
