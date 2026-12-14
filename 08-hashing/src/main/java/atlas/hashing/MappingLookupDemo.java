package atlas.hashing;

import java.util.List;

public final class MappingLookupDemo {
    private MappingLookupDemo() { }
    public static void main(String[] args) {
        var commands = List.of(
            new MappingLookup.Operation(MappingLookup.Action.PUT, "Aa", 7),
            new MappingLookup.Operation(MappingLookup.Action.PUT, "BB", 3),
            new MappingLookup.Operation(MappingLookup.Action.PUT, "Aa", null),
            new MappingLookup.Operation(MappingLookup.Action.GET, "Aa", null),
            new MappingLookup.Operation(MappingLookup.Action.REMOVE, "BB", null));
        for (var step : MappingLookup.trace(commands)) {
            System.out.println(step.operation() + " => " + step.result());
            System.out.println(step.after());
        }
    }
}
