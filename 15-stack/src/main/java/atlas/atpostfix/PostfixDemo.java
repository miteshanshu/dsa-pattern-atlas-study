package atlas.atpostfix;

/** Prints the conversion row's lesson, its shapes and the official examples of both practice problems. */
public final class PostfixDemo {
    private PostfixDemo() {
    }

    public static void main(String[] args) {
        String lesson = "a+b*c";
        ShuntResult stack = ShuntingYard.stack(lesson);
        ShuntResult rec = ShuntingYard.recursive(lesson);
        System.out.println("lesson " + lesson);
        System.out.println("stack     gives " + stack.postfix() + " reads " + stack.reads() + " pushes " + stack.pushes() + " pops " + stack.pops() + " waiting " + stack.waiting());
        System.out.println("recursive gives " + rec.postfix() + " reads " + rec.reads() + " pushes " + rec.pushes() + " pops " + rec.pops());
        System.out.println("paren   gives " + ShuntingYard.stack("a*(b+c)").postfix());
        System.out.println("two     gives " + ShuntingYard.stack("(a+b)*(c-d)").postfix());
        System.out.println("flat    gives " + ShuntingYard.stack("a-b-c").postfix());
        System.out.println("power   gives " + ShuntingYard.stack("a^b^c").postfix());
        System.out.println("1006 first gives " + Q1006.clumsy(4) + ", second gives " + Q1006.clumsy(10));
        System.out.println("640 first gives " + Q640.solveEquation("x+5-3+x=6+x-2") + ", second gives " + Q640.solveEquation("x=x")
                + ", third gives " + Q640.solveEquation("2x=x"));
    }
}
