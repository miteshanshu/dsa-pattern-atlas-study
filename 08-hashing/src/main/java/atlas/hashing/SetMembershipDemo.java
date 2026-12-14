package atlas.hashing;

import java.util.List;

public final class SetMembershipDemo {
    private SetMembershipDemo() { }
    public static void main(String[] args) {
        var steps = SetMembership.trace(List.of(
            new SetMembership.Operation(SetMembership.Action.ADD, "Aa"),
            new SetMembership.Operation(SetMembership.Action.ADD, "BB"),
            new SetMembership.Operation(SetMembership.Action.ADD, new String("Aa")),
            new SetMembership.Operation(SetMembership.Action.CONTAINS, "BB"),
            new SetMembership.Operation(SetMembership.Action.REMOVE, "Aa"),
            new SetMembership.Operation(SetMembership.Action.CONTAINS, "BB")));
        for (var step : steps)
            System.out.println(step.operation() + " result=" + step.result()
                + " size=" + step.after().size() + " buckets=" + step.after().buckets());
        System.out.println("first=" + SetMembership.firstOccurrences(List.of("BB", "Aa", "BB", "C")));
        System.out.println("queries=" + SetMembership.membership(List.of("Aa", "BB"), List.of("BB", "Z", "BB")));
    }
}
