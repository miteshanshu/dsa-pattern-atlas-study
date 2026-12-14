package atlas.graphs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 721. Accounts Merge.
 *
 * <p>An account is a name and a list of emails, and two accounts are the same person when they
 * share one email. Each email is given a number, and the emails of one account are joined into
 * one group, so an email that appears twice joins the two accounts that carry it. The answer is
 * one group per set of joined emails, with the name taken from the account that first carried
 * the group and the emails sorted inside it.
 */
public final class Q721 {
    private Q721() {
    }

    public static List<List<String>> accountsMerge(List<List<String>> accounts) {
        if (accounts == null) {
            throw new IllegalArgumentException("the accounts are required");
        }
        Map<String, Integer> number = new LinkedHashMap<>();
        List<String> owner = new ArrayList<>();
        List<String> name = new ArrayList<>();
        for (List<String> account : accounts) {
            if (account == null || account.size() < 2) {
                throw new IllegalArgumentException("an account needs a name and an email");
            }
            String holder = account.get(0);
            if (holder == null || holder.isBlank()) {
                throw new IllegalArgumentException("an account needs a name");
            }
            for (int at = 1; at < account.size(); at++) {
                String email = account.get(at);
                if (email == null || email.isBlank()) {
                    throw new IllegalArgumentException("an account carries a blank email");
                }
                if (!number.containsKey(email)) {
                    number.put(email, owner.size());
                    owner.add(holder);
                    name.add(email);
                }
            }
        }
        DisjointSet ds = new DisjointSet(owner.size());
        for (List<String> account : accounts) {
            String head = account.get(1);
            int first = number.get(head);
            for (int at = 2; at < account.size(); at++) {
                ds.union(first, number.get(account.get(at)));
            }
        }
        Map<Integer, List<String>> grouped = new LinkedHashMap<>();
        Map<Integer, String> heldBy = new HashMap<>();
        for (Map.Entry<String, Integer> entry : number.entrySet()) {
            int root = ds.find(entry.getValue());
            grouped.computeIfAbsent(root, key -> new ArrayList<>()).add(entry.getKey());
            heldBy.putIfAbsent(root, owner.get(entry.getValue()));
        }
        List<List<String>> answer = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> entry : grouped.entrySet()) {
            List<String> emails = entry.getValue();
            Collections.sort(emails);
            List<String> merged = new ArrayList<>(emails.size() + 1);
            merged.add(heldBy.get(entry.getKey()));
            merged.addAll(emails);
            answer.add(merged);
        }
        return answer;
    }
}
