package atlas.stack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StackPracticeTest {
    @Test
    void buildArrayOfficialExamples() {
        assertEquals(List.of("Push", "Push", "Pop", "Push"), Q1441.buildArray(new int[] {1, 3}, 3));
        assertEquals(List.of("Push", "Push", "Push"), Q1441.buildArray(new int[] {1, 2, 3}, 3));
        assertEquals(List.of("Push", "Push"), Q1441.buildArray(new int[] {1, 2}, 4));
    }

    @Test
    void theOperationsBuildTheTargetOnTheStack() {
        assertEquals(List.of(1, 3), Q1441.replay(Q1441.buildArray(new int[] {1, 3}, 3)));
        assertEquals(List.of(1, 2, 3), Q1441.replay(Q1441.buildArray(new int[] {1, 2, 3}, 3)));
        assertEquals(List.of(2, 3, 4), Q1441.replay(Q1441.buildArray(new int[] {2, 3, 4}, 4)));
    }

    @Test
    void buildArrayAgreesWithAReferenceOnRandomTargets() {
        Random random = new Random(1441);
        for (int round = 0; round < 100; round++) {
            int n = 1 + random.nextInt(8);
            List<Integer> picked = new ArrayList<>();
            for (int value = 1; value <= n; value++) {
                if (random.nextBoolean()) {
                    picked.add(value);
                }
            }
            if (picked.isEmpty()) {
                picked.add(n);
            }
            int[] target = picked.stream().mapToInt(Integer::intValue).toArray();
            List<String> operations = Q1441.buildArray(target, n);
            assertEquals(picked, Q1441.replay(operations), "round " + round);
            int pushes = 0;
            for (String op : operations) {
                if (op.equals("Push")) {
                    pushes++;
                }
            }
            assertEquals(picked.get(picked.size() - 1), pushes, "pushes reach the last target round " + round);
        }
    }

    @Test
    void simplifyPathOfficialExamples() {
        assertEquals("/home", Q71.simplifyPath("/home/"));
        assertEquals("/home/foo", Q71.simplifyPath("/home//foo/"));
        assertEquals("/home/user/Pictures", Q71.simplifyPath("/home/user/Documents/../Pictures"));
        assertEquals("/", Q71.simplifyPath("/../"));
        assertEquals("/.../b/d", Q71.simplifyPath("/.../a/../b/c/../d/./"));
    }

    @Test
    void simplifyPathAgreesWithAReferenceOnRandomPaths() {
        Random random = new Random(71);
        for (int round = 0; round < 100; round++) {
            String path = randomPath(random);
            String simplified = Q71.simplifyPath(path);
            assertEquals(reference(path), simplified, "round " + round + " path " + path);
            assertTrue(simplified.startsWith("/"), "starts at the root round " + round);
            assertTrue(simplified.equals("/") || !simplified.endsWith("/"), "no trailing slash round " + round);
            assertTrue(!simplified.contains("//"), "no doubled slash round " + round);
        }
    }

    private static String randomPath(Random random) {
        int parts = 1 + random.nextInt(6);
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < parts; i++) {
            out.append('/');
            int pick = random.nextInt(6);
            if (pick == 0) {
                continue;
            }
            out.append(pick == 1 ? ".." : pick == 2 ? "." : "d" + random.nextInt(4));
        }
        if (random.nextBoolean()) {
            out.append('/');
        }
        return out.toString();
    }

    private static String reference(String path) {
        List<String> parts = new ArrayList<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            }
            if (part.equals("..")) {
                if (!parts.isEmpty()) {
                    parts.remove(parts.size() - 1);
                }
                continue;
            }
            parts.add(part);
        }
        StringBuilder out = new StringBuilder();
        for (String part : parts) {
            out.append('/').append(part);
        }
        return out.length() == 0 ? "/" : out.toString();
    }
}
