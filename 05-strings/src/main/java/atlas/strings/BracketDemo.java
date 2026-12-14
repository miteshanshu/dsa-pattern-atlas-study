package atlas.strings;

public final class BracketDemo {
    private BracketDemo() { }
    public static void main(String[] args) {
        System.out.println(BracketValidation.byDeque("([]){}"));
        System.out.println(BracketValidation.byDeque("([)]"));
        System.out.println(BracketValidation.byArray(""));
        System.out.println(BracketValidation.removeOuter("(()())(())"));
    }
}
