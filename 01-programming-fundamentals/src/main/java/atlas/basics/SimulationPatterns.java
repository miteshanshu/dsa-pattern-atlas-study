package atlas.basics;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class SimulationPatterns {
  private SimulationPatterns() {}

  public record Position(int x, int y, int direction) {}

  /** direction 0=N,1=E,2=S,3=W. One block only, not an infinite-motion verdict. */
  public static Position walk(String commands) {
    Objects.requireNonNull(commands, "commands");
    int x = 0, y = 0, direction = 0;
    int[][] delta = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    for (int i = 0; i < commands.length(); i++) {
      switch (commands.charAt(i)) {
        case 'L' -> direction = (direction + 3) % 4;
        case 'R' -> direction = (direction + 1) % 4;
        case 'G' -> {
          x += delta[direction][0];
          y += delta[direction][1];
        }
        default -> throw new IllegalArgumentException("Expected G, L or R");
      }
    }
    return new Position(x, y, direction);
  }

  /** Event delta changes the current balance. Input order breaks timestamp ties. */
  public record Event(long time, long delta) {}

  public static long balanceAfter(List<Event> events, long initial) {
    Objects.requireNonNull(events, "events");
    List<Event> ordered = new ArrayList<>(events);
    for (Event e : ordered) Objects.requireNonNull(e, "event");
    ordered.sort(Comparator.comparingLong(Event::time));
    long balance = initial;
    for (Event e : ordered) balance = Math.addExact(balance, e.delta());
    return balance;
  }

  /** Direct count-up simulation with a bounded state update. */
  public static long energyAfter(String commands, long initial) {
    Objects.requireNonNull(commands, "commands");
    long energy = initial;
    for (int i = 0; i < commands.length(); i++) {
      char c = commands.charAt(i);
      if (c == '+') energy = Math.addExact(energy, 1);
      else if (c == '-') energy = Math.subtractExact(energy, 1);
      else throw new IllegalArgumentException("Expected + or -");
    }
    return energy;
  }
}
