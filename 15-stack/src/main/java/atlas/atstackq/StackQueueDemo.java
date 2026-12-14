package atlas.atstackq;

import java.util.Arrays;

/** Prints the lesson sequence, both queue-backed forms and the two practice problems. */
public final class StackQueueDemo {
    private StackQueueDemo() {}

    public static void main(String[] args) {
        OneQueueStack one = new OneQueueStack();
        TwoQueueStack two = new TwoQueueStack();
        for (int v : new int[]{1, 2, 3}) {
            one.push(v);
            two.push(v);
        }
        int onePop = one.pop();
        int twoPop = two.pop();
        System.out.println("lesson push 1, push 2, push 3, pop, top");
        System.out.println("pop     one " + onePop + " two " + twoPop);
        System.out.println("top     one " + one.top() + " two " + two.top());
        System.out.println("one     " + one.stats());
        System.out.println("two     " + two.stats());
        Q225 stack = new Q225();
        stack.push(1);
        stack.push(2);
        System.out.println("225     top " + stack.top() + " pop " + stack.pop() + " empty " + stack.empty());
        int[] deck = {17, 13, 11, 2, 3, 5, 7};
        System.out.println("950     " + Arrays.toString(Q950.deckRevealedIncreasing(deck)));
    }
}
