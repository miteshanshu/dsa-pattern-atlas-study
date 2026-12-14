package atlas.atgas;

/** A ring of stops, each with the petrol it gives and the petrol the next leg costs. */
public final class Tour {

    private final int[] petrol;
    private final int[] cost;

    public Tour(int[] petrol, int[] cost) {
        if (petrol == null || cost == null) {
            throw new IllegalArgumentException("petrol and cost must not be null");
        }
        if (petrol.length == 0) {
            throw new IllegalArgumentException("a tour has at least one stop");
        }
        if (petrol.length != cost.length) {
            throw new IllegalArgumentException("every stop gives and costs one number");
        }
        for (int i = 0; i < petrol.length; i++) {
            if (petrol[i] < 0 || cost[i] < 0) {
                throw new IllegalArgumentException("petrol and cost are zero or more");
            }
        }
        this.petrol = petrol.clone();
        this.cost = cost.clone();
    }

    public int stops() {
        return petrol.length;
    }

    public int petrol(int stop) {
        check(stop);
        return petrol[stop];
    }

    public int cost(int stop) {
        check(stop);
        return cost[stop];
    }

    /** What one stop adds to the tank: its petrol less the leg that leaves it. */
    public int net(int stop) {
        check(stop);
        return petrol[stop] - cost[stop];
    }

    private void check(int stop) {
        if (stop < 0 || stop >= petrol.length) {
            throw new IllegalArgumentException("stop out of range");
        }
    }
}
