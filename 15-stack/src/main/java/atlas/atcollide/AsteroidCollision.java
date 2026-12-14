package atlas.atcollide;

import java.util.Arrays;

/** The asteroid row in two forms: the repeated pair scan and one stack pass. */
public final class AsteroidCollision {
    private AsteroidCollision() {
    }

    /** Resolve the first colliding pair, then rescan from the left, until no pair collides. */
    public static CollisionResult brute(int[] asteroids) {
        int[] cur = asteroids.clone();
        int n = cur.length;
        int reads = 0;
        int pushes = asteroids.length;
        int pops = 0;
        int destroyed = 0;
        while (true) {
            boolean hit = false;
            for (int i = 0; i + 1 < n; i++) {
                reads += 2;
                int left = cur[i];
                int right = cur[i + 1];
                if (left > 0 && right < 0) {
                    if (left + right == 0) {
                        for (int j = i; j + 2 < n; j++) {
                            cur[j] = cur[j + 2];
                        }
                        n -= 2;
                        pops += 2;
                        destroyed += 2;
                    } else if (left > -right) {
                        for (int j = i + 1; j + 1 < n; j++) {
                            cur[j] = cur[j + 1];
                        }
                        n -= 1;
                        pops += 1;
                        destroyed += 1;
                    } else {
                        for (int j = i; j + 1 < n; j++) {
                            cur[j] = cur[j + 1];
                        }
                        n -= 1;
                        pops += 1;
                        destroyed += 1;
                    }
                    hit = true;
                    break;
                }
            }
            if (!hit) {
                break;
            }
        }
        return new CollisionResult(Arrays.copyOf(cur, n), reads, pushes, pops, destroyed);
    }

    /** One pass with a stack: a right mover only meets a left mover that arrives after it. */
    public static CollisionResult stack(int[] asteroids) {
        int[] st = new int[asteroids.length];
        int top = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        int destroyed = 0;
        for (int a : asteroids) {
            reads++;
            boolean alive = true;
            while (alive && a < 0 && top > 0 && st[top - 1] > 0) {
                reads++;
                int left = st[top - 1];
                if (left < -a) {
                    top--;
                    pops++;
                    destroyed++;
                } else if (left == -a) {
                    top--;
                    pops++;
                    destroyed += 2;
                    alive = false;
                } else {
                    destroyed++;
                    alive = false;
                }
            }
            if (alive) {
                st[top++] = a;
                pushes++;
            }
        }
        return new CollisionResult(Arrays.copyOf(st, top), reads, pushes, pops, destroyed);
    }
}
