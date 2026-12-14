package atlas.atminstack;

/** Prints the lesson operation sequence, the two forms of the min stack and the two practice problems. */
public final class MinStackDemo {
    private MinStackDemo() {}

    public static void main(String[] args) {
        int[] ops = {5, 2, 7};
        AuxStack aux = new AuxStack();
        EncodedStack enc = new EncodedStack();
        StringBuilder auxMins = new StringBuilder();
        StringBuilder encMins = new StringBuilder();
        for (int v : ops) {
            aux.push(v);
            enc.push(v);
        }
        auxMins.append(aux.min()).append(' ');
        encMins.append(enc.min()).append(' ');
        aux.pop();
        enc.pop();
        auxMins.append(aux.min()).append(' ');
        encMins.append(enc.min()).append(' ');
        aux.pop();
        enc.pop();
        auxMins.append(aux.min());
        encMins.append(enc.min());
        System.out.println("lesson push 5, push 2, push 7, pop, pop");
        System.out.println("aux     mins " + auxMins + " " + aux.stats());
        System.out.println("encoded mins " + encMins + " " + enc.stats());
        System.out.println("top     aux " + aux.top() + " encoded " + enc.top());
        System.out.println("2293 first gives " + Q2293.minMaxGame(new int[]{1, 3, 5, 2, 4, 8, 2, 2}));
        System.out.println("2293 second gives " + Q2293.minMaxGame(new int[]{3}));
        Q2671 tracker = new Q2671();
        tracker.add(3);
        tracker.add(3);
        System.out.println("2671 first gives " + tracker.hasFrequency(2));
        Q2671 second = new Q2671();
        second.add(1);
        second.deleteOne(1);
        System.out.println("2671 second gives " + second.hasFrequency(1));
    }
}
