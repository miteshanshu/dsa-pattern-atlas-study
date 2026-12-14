package atlas.atprefix;

/** Prints the lesson expression, the shapes and the official examples of both problems. */
public final class PrefixDemo {
    private PrefixDemo() {
    }

    public static void main(String[] args) {
        System.out.println("lesson a+b*c");
        PrefixResult st = InfixToPrefix.stack("a+b*c");
        System.out.println("stack     gives " + st.prefix() + " reads " + st.reads() + " pushes " + st.pushes()
                + " pops " + st.pops() + " waiting " + st.waiting());
        PrefixResult rc = InfixToPrefix.recursive("a+b*c");
        System.out.println("recursive gives " + rc.prefix() + " reads " + rc.reads() + " pushes " + rc.pushes()
                + " pops " + rc.pops());
        System.out.println("paren   gives " + InfixToPrefix.stack("a*(b+c)").prefix());
        System.out.println("two     gives " + InfixToPrefix.stack("(a+b)*(c-d)").prefix());
        System.out.println("flat    gives " + InfixToPrefix.stack("a-b-c").prefix());
        System.out.println("power   gives " + InfixToPrefix.stack("a^b^c").prefix());
        System.out.println("736 first gives " + Q736.evaluate("(let x 2 (mult x (let x 3 y 4 (add x y))))")
                + ", second gives " + Q736.evaluate("(let x 3 x 2 x)")
                + ", third gives " + Q736.evaluate("(let x 1 y 2 x (add x y) (add x y))"));
        System.out.println("385 first gives " + Q385.deserialize("324")
                + ", second gives " + Q385.deserialize("[123,[456,[789]]]"));
    }
}
