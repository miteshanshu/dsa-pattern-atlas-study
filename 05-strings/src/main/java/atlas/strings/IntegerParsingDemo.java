package atlas.strings;

public final class IntegerParsingDemo {
    private IntegerParsingDemo() { }
    public static void main(String[] args) {
        System.out.println(IntegerParsing.atoiStateMachine("   -042"));
        System.out.println(IntegerParsing.atoiIndexed("2147483648tail"));
        System.out.println(IntegerParsing.atoiStateMachine("words and 987"));
        System.out.println(IntegerParsing.reverseChecked(-123));
    }
}
