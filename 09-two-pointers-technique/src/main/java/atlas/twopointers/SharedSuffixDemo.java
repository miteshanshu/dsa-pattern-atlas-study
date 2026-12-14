package atlas.twopointers;

import atlas.twopointers.SharedSuffix.Node;

public final class SharedSuffixDemo {
    private SharedSuffixDemo() { }
    public static void main(String[] args) {
        Node c = new Node(7); c.next = new Node(7);
        Node a = new Node(7); a.next = new Node(7); a.next.next = c;
        Node b = new Node(7); b.next = c;
        var trace = SharedSuffix.traceChecked(a, b);
        for (var row : trace.guards())
            System.out.println("update=" + row.update() + " A=" + row.firstId()
                    + " B=" + row.secondId());
        System.out.println("intersectionIsC=" + (trace.intersection() == c));
        System.out.println("sameValueDisjoint="
                + (SharedSuffix.switchChecked(new Node(7), new Node(7)) == null));
        System.out.println("originalLinks=" + (a.next.next == c && b.next == c));
    }
}
