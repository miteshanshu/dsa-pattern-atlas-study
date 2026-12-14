package atlas.strings;

public final class EditDistanceDemo {
    private EditDistanceDemo() { }
    public static void main(String[] args) {
        System.out.println(EditDistance.distanceTable("horse", "ros"));
        System.out.println(EditDistance.distanceRolling("intention", "execution"));
        System.out.println(EditDistance.align("cat", "cut"));
    }
}
