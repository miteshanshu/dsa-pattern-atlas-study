package atlas.atprefixeval;

import java.util.List;

/** Prints the numbers the lesson, the shapes and the two practice problems show. */
public final class PrefixDemo {
    private PrefixDemo() {}

    public static void main(String[] args) {
        String lesson = "* + 2 3 4";
        EvalResult stack = PrefixEvaluator.stack(lesson);
        EvalResult recursive = PrefixEvaluator.recursive(lesson);
        System.out.println("lesson " + lesson.replace(" ", ""));
        System.out.println("stack     gives " + stack.value() + " reads " + stack.reads() + " pushes " + stack.pushes()
                + " pops " + stack.pops() + " waiting " + stack.waiting());
        System.out.println("recursive gives " + recursive.value() + " reads " + recursive.reads() + " pushes "
                + recursive.pushes() + " pops " + recursive.pops());
        System.out.println("sum     gives " + PrefixEvaluator.stack("+ 2 3").value());
        System.out.println("chain   gives " + PrefixEvaluator.stack("- + 5 * + 1 2 4 3").value());
        System.out.println("minus   gives " + PrefixEvaluator.stack("- 7 4").value());
        System.out.println("divide  gives " + PrefixEvaluator.stack("/ 6 2").value());
        System.out.println("1807 first gives " + Q1807.evaluate("(name)is(age)yearsold",
                List.of(List.of("name", "bob"), List.of("age", "two")))
                + ", second gives " + Q1807.evaluate("hi(name)", List.of(List.of("a", "b")))
                + ", third gives " + Q1807.evaluate("(a)(a)(a)aaa", List.of(List.of("a", "yes"))));
        System.out.println("2116 first gives " + Q2116.canBeValid("))()))", "010100")
                + ", second gives " + Q2116.canBeValid("()()", "0000")
                + ", third gives " + Q2116.canBeValid(")", "0"));
    }
}
