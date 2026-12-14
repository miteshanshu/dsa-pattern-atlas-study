package atlas.strings;

public final class StringTransformationDemo {
    private StringTransformationDemo() { }
    public static void main(String[] args) {
        System.out.println(StringTransformation.canMoveLR("RXXLRXRXL", "XRLXXRRLX"));
        System.out.println(StringTransformation.planLR("RXXLRXRXL", "XRLXXRRLX"));
        System.out.println(StringTransformation.planDeletions("sea", "eat"));
        System.out.println(StringTransformation.minimumDeletionsRolling("leetcode", "etco"));
    }
}
