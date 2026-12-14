package atlas.atstack2;

/** Prints the lesson expression, the shapes and the official examples of both problems. */
public final class EvalDemo {
    private EvalDemo() {
    }

    public static void main(String[] args) {
        System.out.println("lesson 23+4*");
        EvalResult st = PostfixEvaluator.stack("23+4*");
        System.out.println("stack     gives " + st.value() + " reads " + st.reads() + " pushes " + st.pushes()
                + " pops " + st.pops() + " waiting " + st.waiting());
        EvalResult rc = PostfixEvaluator.recursive("23+4*");
        System.out.println("recursive gives " + rc.value() + " reads " + rc.reads() + " pushes " + rc.pushes()
                + " pops " + rc.pops());
        System.out.println("sum     gives " + PostfixEvaluator.stack("23+").value());
        System.out.println("chain   gives " + PostfixEvaluator.stack("34+2*").value());
        System.out.println("minus   gives " + PostfixEvaluator.stack("52-").value());
        System.out.println("divide  gives " + PostfixEvaluator.stack("93/").value());
        System.out.println("2331 first gives " + Q2331.evaluateTree(tree()) + ", second gives "
                + Q2331.evaluateTree(new BoolNode(0)));
        System.out.println("1111 first gives " + show(Q1111.maxDepthAfterSplit("(()())"))
                + ", second gives " + show(Q1111.maxDepthAfterSplit("()(())()")));
    }

    private static BoolNode tree() {
        return new BoolNode(2, new BoolNode(1), new BoolNode(3, new BoolNode(0), new BoolNode(1)));
    }

    private static String show(int[] a) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < a.length; i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(a[i]);
        }
        return out.toString();
    }
}
