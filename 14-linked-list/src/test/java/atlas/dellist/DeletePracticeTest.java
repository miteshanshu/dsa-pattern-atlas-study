package atlas.dellist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DeletePracticeTest {
    @Test
    void deleteNodesFollowsTheOfficialExamples() {
        assertArrayEquals(new int[] {4, 5}, DelNodeArray.toArray(
                DeleteNodes3217.removeNodes(DeleteList.of(1, 2, 3, 4, 5).head(), new int[] {1, 2, 3})));
        assertArrayEquals(new int[] {2, 2, 2}, DelNodeArray.toArray(
                DeleteNodes3217.removeNodes(DeleteList.of(1, 2, 1, 2, 1, 2).head(), new int[] {1})));
        assertArrayEquals(new int[] {1, 2, 3, 4}, DelNodeArray.toArray(
                DeleteNodes3217.removeNodes(DeleteList.of(1, 2, 3, 4).head(), new int[] {5})));
    }

    @Test
    void deleteNodesCanEmptyTheList() {
        assertArrayEquals(new int[] {}, DelNodeArray.toArray(
                DeleteNodes3217.removeNodes(DeleteList.of(1, 1, 1).head(), new int[] {1})));
    }

    @Test
    void deleteNodesAgreesWithAnArrayFilter() {
        Random random = new Random(3217);
        for (int round = 0; round < 100; round++) {
            int length = 1 + random.nextInt(20);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = 1 + random.nextInt(10);
            boolean[] present = new boolean[11];
            int count = random.nextInt(5);
            int[] nums = new int[count];
            for (int i = 0; i < count; i++) {
                int value = 1 + random.nextInt(10);
                nums[i] = value;
                present[value] = true;
            }
            List<Integer> expected = new ArrayList<>();
            for (int value : values) if (!present[value]) expected.add(value);
            DeleteList list = DeleteList.of(values);
            int[] actual = DelNodeArray.toArray(DeleteNodes3217.removeNodes(list.head(), nums));
            assertArrayEquals(expected.stream().mapToInt(Integer::intValue).toArray(), actual);
        }
    }

    @Test
    void removeZeroSumFollowsTheOfficialExamples() {
        assertArrayEquals(new int[] {3, 1}, DelNodeArray.toArray(
                RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(1, 2, -3, 3, 1).head())));
        assertArrayEquals(new int[] {1, 2, 4}, DelNodeArray.toArray(
                RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(1, 2, 3, -3, 4).head())));
        assertArrayEquals(new int[] {1}, DelNodeArray.toArray(
                RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(1, 2, 3, -3, -2).head())));
    }

    @Test
    void removeZeroSumHandlesAWholeListRun() {
        assertArrayEquals(new int[] {}, DelNodeArray.toArray(
                RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(1, -1).head())));
        assertArrayEquals(new int[] {5}, DelNodeArray.toArray(
                RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(2, -2, 5, 3, -3).head())));
    }

    @Test
    void removeZeroSumLeavesNoZeroSumRun() {
        Random random = new Random(1171);
        for (int round = 0; round < 100; round++) {
            int length = 1 + random.nextInt(15);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = random.nextInt(7) - 3;
            int[] actual = DelNodeArray.toArray(RemoveZeroSum1171.removeZeroSumSublists(DeleteList.of(values).head()));
            for (int start = 0; start < actual.length; start++) {
                int sum = 0;
                for (int end = start; end < actual.length; end++) {
                    sum += actual[end];
                    assertFalse(sum == 0, "zero sum run in " + java.util.Arrays.toString(actual));
                }
            }
        }
    }

    @Test
    void removeNthFromEndFollowsTheOfficialExamples() {
        assertArrayEquals(new int[] {1, 2, 3, 5}, DelNodeArray.toArray(
                RemoveNth19.removeNthFromEnd(DeleteList.of(1, 2, 3, 4, 5).head(), 2)));
        assertArrayEquals(new int[] {}, DelNodeArray.toArray(
                RemoveNth19.removeNthFromEnd(DeleteList.of(1).head(), 1)));
        assertArrayEquals(new int[] {1}, DelNodeArray.toArray(
                RemoveNth19.removeNthFromEnd(DeleteList.of(1, 2).head(), 1)));
    }

    @Test
    void removeNthFromEndAgreesWithAnArrayReference() {
        Random random = new Random(19);
        for (int round = 0; round < 100; round++) {
            int length = 1 + random.nextInt(30);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = random.nextInt(100);
            int n = 1 + random.nextInt(length);
            List<Integer> expected = new ArrayList<>();
            for (int i = 0; i < length; i++) if (i != length - n) expected.add(values[i]);
            int[] actual = DelNodeArray.toArray(RemoveNth19.removeNthFromEnd(DeleteList.of(values).head(), n));
            assertArrayEquals(expected.stream().mapToInt(Integer::intValue).toArray(), actual);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        org.junit.jupiter.api.Assertions.assertFalse(condition, message);
    }
}
