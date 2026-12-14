import java.util.HashSet;
import java.util.Set;

/**
 * Unique Email Addresses (LeetCode 929), standalone: split at the at sign, keep the local name up to its
 * first plus, drop the dots in the local name, and count the distinct results.
 */
public final class UniqueMail {
    private UniqueMail() { }

    public static int count(String[] emails) {
        Set<String> seen = new HashSet<>();
        for (String email : emails) {
            int at = email.indexOf('@');
            String local = email.substring(0, at);
            String domain = email.substring(at + 1);
            int plus = local.indexOf('+');
            if (plus >= 0) {
                local = local.substring(0, plus);
            }
            seen.add(local.replace(".", "") + "@" + domain);
        }
        return seen.size();
    }

    public static void main(String[] args) {
        System.out.println(count(new String[] {"test.email+alex@leetcode.com", "testemail+david@lee.tcode.com"}));
    }
}
