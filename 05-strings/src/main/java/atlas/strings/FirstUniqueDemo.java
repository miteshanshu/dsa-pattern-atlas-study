package atlas.strings;

public final class FirstUniqueDemo {
    private FirstUniqueDemo() { }
    public static void main(String[] args) {
        System.out.println(FirstUnique.lowercaseIndex("loveleetcode"));
        String text = "\uD83D\uDE00\uD83D\uDE01\uD83D\uDE00";
        System.out.println(FirstUnique.unitIndex(text));
        System.out.println(FirstUnique.codePointOffset(text));
        System.out.println(FirstUnique.lowercaseIndex("aabb"));
    }
}
