package atlas.atmulti;

/** The same minutes found without a queue: relax every fresh cell against its neighbours until nothing changes. */
public final class RottingOracle {

    private RottingOracle() {
    }

    public static int minutes(Grid grid) {
        if (grid == null) {
            throw new IllegalArgumentException("grid must not be null");
        }
        int size = grid.size();
        int[] distance = new int[size];
        for (int cell = 0; cell < size; cell++) {
            int value = grid.at(cell);
            if (value == Rotting.ROTTEN) {
                distance[cell] = 0;
            } else if (value == Rotting.FRESH) {
                distance[cell] = -1;
            } else if (value == Rotting.EMPTY) {
                distance[cell] = -2;
            } else {
                throw new IllegalArgumentException("a cell is empty, fresh or rotten");
            }
        }
        int[] around = new int[4];
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int cell = 0; cell < size; cell++) {
                if (grid.at(cell) != Rotting.FRESH) {
                    continue;
                }
                int best = -1;
                int found = grid.neighbours(cell, around);
                for (int k = 0; k < found; k++) {
                    int seen = distance[around[k]];
                    if (seen >= 0 && (best < 0 || seen + 1 < best)) {
                        best = seen + 1;
                    }
                }
                if (best >= 0 && (distance[cell] < 0 || best < distance[cell])) {
                    distance[cell] = best;
                    changed = true;
                }
            }
        }
        int minutes = 0;
        for (int cell = 0; cell < size; cell++) {
            if (grid.at(cell) != Rotting.FRESH) {
                continue;
            }
            if (distance[cell] < 0) {
                return -1;
            }
            minutes = Math.max(minutes, distance[cell]);
        }
        return minutes;
    }
}
