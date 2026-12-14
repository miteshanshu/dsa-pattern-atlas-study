package atlas.searching;

public final class LinearSearchDemo {
    private LinearSearchDemo() { }
    public static void main(String[] args) {
        int[] values = {4, 7, 4, 2};
        System.out.println(LinearSearch.inspectFirst(values, 4));
        System.out.println(LinearSearch.allIndices(values, 4));
        System.out.println(LinearSearch.sortedTargetIndicesByCounting(values, 4));
        System.out.println(LinearSearch.wordsContaining(new String[]{"leet", "code"}, 'e'));
    }
}
