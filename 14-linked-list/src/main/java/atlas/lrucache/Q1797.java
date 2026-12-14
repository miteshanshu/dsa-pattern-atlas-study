package atlas.lrucache;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Problem 1797, Design Authentication Manager.
 * The map holds each live token's expiry, and a heap of expiries says which token to drop next,
 * so a purge is charged to the token it removes and every call costs its own work plus its share of the purging.
 */
public final class Q1797 {
    private static final class Stamp {
        final int expiry;
        final String token;

        Stamp(int expiry, String token) {
            this.expiry = expiry;
            this.token = token;
        }
    }

    private final int timeToLive;
    private final Map<String, Integer> expiry = new HashMap<>();
    private final PriorityQueue<Stamp> byExpiry =
            new PriorityQueue<>((left, right) -> Integer.compare(left.expiry, right.expiry));

    public Q1797(int timeToLive) {
        this.timeToLive = timeToLive;
    }

    public void generate(String tokenId, int currentTime) {
        purge(currentTime);
        expiry.put(tokenId, currentTime + timeToLive);
        byExpiry.add(new Stamp(currentTime + timeToLive, tokenId));
    }

    public void renew(String tokenId, int currentTime) {
        purge(currentTime);
        if (!expiry.containsKey(tokenId)) {
            return;
        }
        expiry.put(tokenId, currentTime + timeToLive);
        byExpiry.add(new Stamp(currentTime + timeToLive, tokenId));
    }

    public int countUnexpiredTokens(int currentTime) {
        purge(currentTime);
        return expiry.size();
    }

    /** Drops every token whose expiry is at or before the current time, because expiry happens before the action. */
    private void purge(int currentTime) {
        while (!byExpiry.isEmpty() && byExpiry.peek().expiry <= currentTime) {
            Stamp stamp = byExpiry.poll();
            Integer held = expiry.get(stamp.token);
            if (held != null && held == stamp.expiry) {
                expiry.remove(stamp.token);
            }
        }
    }
}
