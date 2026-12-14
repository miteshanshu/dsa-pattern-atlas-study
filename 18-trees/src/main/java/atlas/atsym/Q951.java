package atlas.atsym;

/** LeetCode 951. Flip Equivalent Binary Trees. */
public final class Q951 {

    private Q951() {
    }

    public static boolean flipEquiv(SymNode one, SymNode other) {
        if (one == null || other == null) {
            return one == other;
        }
        if (one.value != other.value) {
            return false;
        }
        return (flipEquiv(one.left, other.left) && flipEquiv(one.right, other.right))
                || (flipEquiv(one.left, other.right) && flipEquiv(one.right, other.left));
    }
}
