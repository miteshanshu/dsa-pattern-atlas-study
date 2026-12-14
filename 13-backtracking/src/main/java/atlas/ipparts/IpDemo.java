package atlas.ipparts;

/** Prints the lesson texts walked through and the official examples of the three problems. */
public final class IpDemo {
    private IpDemo() { }

    public static void main(String[] args) {
        for (String text : new String[] {"25525511135", "1111", "010010"}) {
            RestoreIp.Result r = RestoreIp.walk(text);
            System.out.println(text + " addresses=" + r.count() + " calls=" + r.calls() + " pieces=" + r.pieces()
                    + " refused=" + r.refused() + " pruned=" + r.pruned() + " depth=" + r.depth());
        }
        for (String address : RestoreIp.addresses("25525511135")) {
            System.out.println("  " + address);
        }
        System.out.println("oracle same=" + (RestoreIp.count("010010") == IpOracle.count("010010")));
        System.out.println("929 -> " + UniqueEmails.numUniqueEmails(new String[] {
                "test.email+alex@leetcode.com", "test.e.mail+bob.cathy@leetcode.com", "testemail+david@lee.tcode.com"}));
        System.out.println("816 -> " + AmbiguousCoords.ambiguousCoordinates("(123)").size());
        System.out.println("306 -> " + AdditiveNumber.isAdditiveNumber("112358"));
        System.out.println("306 no -> " + AdditiveNumber.isAdditiveNumber("1023"));
    }
}
