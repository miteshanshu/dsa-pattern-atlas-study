package atlas.searching;

public final class RotatedSearchDemo {
    private RotatedSearchDemo() { }
    public static void main(String[] args) {
        int[] values = {4, 5, 6, 7, 0, 1, 2};
        System.out.println(RotatedSearch.distinct(values, 0));
        System.out.println(RotatedSearch.viaPivot(values, 3));
        System.out.println(RotatedSearch.inspect(values, 0));
        System.out.println(RotatedSearchJudge.search81(new int[]{1, 0, 1, 1, 1}, 0));
    }
}
