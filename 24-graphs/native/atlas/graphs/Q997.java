package atlas.graphs;

/** 997. Find the Town Judge. */
public final class Q997 {
    private Q997() {
    }

    /**
     * Returns the label of the town judge, or minus one when nobody can be the judge.
     *
     * <p>A trust is a directed edge: it leaves the person who trusts and enters the person
     * trusted. The judge is trusted by everyone else and trusts nobody, so the judge is the one
     * vertex whose in degree is the number of people minus one and whose out degree is zero. The
     * two counts are kept apart, because one directed edge moves both of them at once.
     */
    public static int findJudge(int n, int[][] trust) {
        if (n <= 0) {
            throw new IllegalArgumentException("the people count is required");
        }
        int[] trustedBy = new int[n + 1];
        int[] trusts = new int[n + 1];
        if (trust != null) {
            for (int[] pair : trust) {
                if (pair == null || pair.length != 2) {
                    throw new IllegalArgumentException("each trust joins two people");
                }
                if (pair[0] < 1 || pair[0] > n || pair[1] < 1 || pair[1] > n) {
                    throw new IllegalArgumentException("a person is outside the town");
                }
                trusts[pair[0]]++;
                trustedBy[pair[1]]++;
            }
        }
        for (int person = 1; person <= n; person++) {
            if (trustedBy[person] == n - 1 && trusts[person] == 0) {
                return person;
            }
        }
        return -1;
    }
}
