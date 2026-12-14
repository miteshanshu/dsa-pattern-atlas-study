package atlas.atsim;

/** LeetCode 100. Same Tree. */
public final class Q100 {

    private Q100() {
    }

    public static boolean isSameTree(SimNode p, SimNode q) {
        if (p == null || q == null) {
            return p == q;
        }
        if (p.value != q.value) {
            return false;
        }
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
