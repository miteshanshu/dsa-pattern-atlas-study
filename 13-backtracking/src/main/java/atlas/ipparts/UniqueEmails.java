package atlas.ipparts;

import java.util.HashSet;
import java.util.Set;

/**
 * Unique Email Addresses (LeetCode 929): split at the at sign, drop everything from the first plus in
 * the local name, drop the dots in the local name, and count the distinct results.
 */
public final class UniqueEmails {
    private UniqueEmails() { }

    public static int numUniqueEmails(String[] emails) {
        if (emails == null) {
            throw new IllegalArgumentException("emails must not be null");
        }
        Set<String> seen = new HashSet<>();
        for (String email : emails) {
            if (email == null || email.isEmpty()) {
                throw new IllegalArgumentException("an address must not be empty");
            }
            int at = email.indexOf('@');
            if (at <= 0 || at == email.length() - 1) {
                throw new IllegalArgumentException("an address needs a local name and a domain: " + email);
            }
            String local = email.substring(0, at);
            String domain = email.substring(at + 1);
            int plus = local.indexOf('+');
            if (plus >= 0) {
                local = local.substring(0, plus);
            }
            local = local.replace(".", "");
            seen.add(local + "@" + domain);
        }
        return seen.size();
    }
}
