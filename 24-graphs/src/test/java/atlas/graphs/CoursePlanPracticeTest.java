package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CoursePlanPracticeTest {
    @Test
    void recipesFollowTheFirstOfficialExample() {
        assertEquals(List.of("bread"), Q2115.findAllRecipes(new String[] {"bread"},
                List.of(List.of("yeast", "flour")), new String[] {"yeast", "flour", "corn"}));
    }

    @Test
    void recipesFollowTheSecondOfficialExample() {
        assertEquals(List.of("bread", "sandwich"), Q2115.findAllRecipes(
                new String[] {"bread", "sandwich"},
                List.of(List.of("yeast", "flour"), List.of("bread", "meat")),
                new String[] {"yeast", "flour", "meat"}));
    }

    @Test
    void recipesFollowTheThirdOfficialExampleAndAnswerNothingWithoutSupplies() {
        assertEquals(List.of("bread", "burger", "sandwich"), Q2115.findAllRecipes(
                new String[] {"bread", "sandwich", "burger"},
                List.of(List.of("yeast", "flour"), List.of("bread", "meat"),
                        List.of("sandwich", "meat", "bread")),
                new String[] {"yeast", "flour", "meat"}));
        assertEquals(List.of(), Q2115.findAllRecipes(new String[] {"bread"},
                List.of(List.of("yeast")), new String[0]));
    }

    @Test
    void recipesRefuseUnusableInput() {
        assertThrows(IllegalArgumentException.class,
                () -> Q2115.findAllRecipes(null, List.of(), new String[0]));
        assertThrows(IllegalArgumentException.class,
                () -> Q2115.findAllRecipes(new String[] {"a"}, List.of(), new String[0]));
    }

    @Test
    void parallelCoursesFollowTheFirstOfficialExample() {
        assertEquals(8, Q2050.minimumTime(3, new int[][] {{1, 3}, {2, 3}}, new int[] {3, 2, 5}));
    }

    @Test
    void parallelCoursesFollowTheSecondOfficialExample() {
        assertEquals(12, Q2050.minimumTime(5, new int[][] {{1, 5}, {2, 5}, {3, 5}, {3, 4}, {4, 5}},
                new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    void parallelCoursesAnswerTheLongestCourseWhenNothingWaitsAndRefuseACycle() {
        assertEquals(9, Q2050.minimumTime(3, new int[0][], new int[] {4, 9, 2}));
        assertEquals(-1, Q2050.minimumTime(2, new int[][] {{1, 2}, {2, 1}}, new int[] {1, 1}));
    }

    @Test
    void parallelCoursesRefuseUnusableInput() {
        assertThrows(IllegalArgumentException.class, () -> Q2050.minimumTime(2, null, new int[] {1, 1}));
        assertThrows(IllegalArgumentException.class, () -> Q2050.minimumTime(2, new int[0][], new int[] {1}));
        assertThrows(IllegalArgumentException.class,
                () -> Q2050.minimumTime(2, new int[][] {{1, 3}}, new int[] {1, 1}));
    }
}
