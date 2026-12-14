package atlas.searching;

import java.util.Arrays;

public final class SearchInsertDemo {
    private SearchInsertDemo() { }
    public static void main(String[] args) {
        int[] values = {1, 3, 5, 6};
        System.out.println(SearchInsertPosition.position(values, 0, values.length, 2));
        System.out.println(SearchInsertPosition.position(values, 0, values.length, 7));
        System.out.println(Arrays.toString(SearchInsertPosition.insertCopy(values, 2)));
        System.out.println(SearchInsertJudge.firstBad278(5, version -> version >= 4));
    }
}
