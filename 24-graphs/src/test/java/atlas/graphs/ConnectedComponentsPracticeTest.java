package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConnectedComponentsPracticeTest {
    @Test
    void provincesCountsTwoForAJoinedPairAndALoneCity() {
        assertEquals(2, Q547.findCircleNum(new int[][] {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}));
    }

    @Test
    void provincesCountsThreeWhenNoTwoCitiesAreJoined() {
        assertEquals(3, Q547.findCircleNum(new int[][] {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}));
    }

    @Test
    void provincesCountsOneWhenEveryCityReachesEveryOther() {
        assertEquals(1, Q547.findCircleNum(
                new int[][] {{1, 0, 0, 1}, {0, 1, 1, 0}, {0, 1, 1, 1}, {1, 0, 1, 1}}));
    }

    @Test
    void provincesRefusesAMissingMatrixAnEmptyOneAndOneThatIsNotSquare() {
        assertThrows(IllegalArgumentException.class, () -> Q547.findCircleNum(null));
        assertThrows(IllegalArgumentException.class, () -> Q547.findCircleNum(new int[][] {}));
        assertThrows(IllegalArgumentException.class, () -> Q547.findCircleNum(new int[][] {{1, 0}, {1}}));
        assertThrows(IllegalArgumentException.class, () -> Q547.findCircleNum(new int[][] {{1, 2}, {2, 1}}));
    }

    @Test
    void accountsMergeJoinsTheTwoJohnsThroughTheSharedEmail() {
        assertEquals(List.of(
                List.of("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"),
                List.of("Mary", "mary@mail.com"),
                List.of("John", "johnnybravo@mail.com")),
                Q721.accountsMerge(List.of(
                        List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                        List.of("John", "johnsmith@mail.com", "john00@mail.com"),
                        List.of("Mary", "mary@mail.com"),
                        List.of("John", "johnnybravo@mail.com"))));
    }

    @Test
    void accountsMergeLeavesSeparateNamesSeparate() {
        assertEquals(List.of(
                List.of("Gabe", "Gabe0@m.co", "Gabe1@m.co", "Gabe3@m.co"),
                List.of("Kevin", "Kevin0@m.co", "Kevin3@m.co", "Kevin5@m.co"),
                List.of("Ethan", "Ethan0@m.co", "Ethan4@m.co", "Ethan5@m.co")),
                Q721.accountsMerge(List.of(
                        List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"),
                        List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin0@m.co"),
                        List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"))));
    }

    @Test
    void accountsMergeFollowsASharedEmailThroughASecondAccount() {
        assertEquals(List.of(List.of("Ann", "a@m.co", "b@m.co", "c@m.co")),
                Q721.accountsMerge(List.of(
                        List.of("Ann", "a@m.co"),
                        List.of("Bob", "a@m.co", "b@m.co"),
                        List.of("Cid", "b@m.co", "c@m.co"))));
    }

    @Test
    void accountsMergeRefusesAMissingListAnAccountOfOneEntryAndABlankEmail() {
        assertThrows(IllegalArgumentException.class, () -> Q721.accountsMerge(null));
        assertThrows(IllegalArgumentException.class, () -> Q721.accountsMerge(List.of(List.of("Ann"))));
        assertThrows(IllegalArgumentException.class, () -> Q721.accountsMerge(List.of(List.of("Ann", " "))));
    }
}
