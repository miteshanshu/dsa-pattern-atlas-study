package atlas.strings;

public final class StableDistinctDemo {
    private StableDistinctDemo() { }
    public static void main(String[] args) {
        System.out.println(StableDistinct.unitsWithSet("banana"));
        System.out.println(StableDistinct.lowercaseWithFlags("cbacdcbc"));
        System.out.println(StableDistinct.unitsWithFlags("geEksforGEeks"));
        System.out.println(StableDistinct.codePointsWithSet("\uD83D\uDE00\uD83D\uDE01\uD83D\uDE00"));
    }
}
