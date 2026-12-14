package atlas.arrays;

import java.util.Objects;

/** Removes one minimum occurrence and one maximum occurrence; accepts positive int salaries. */
public final class SalaryTrackingPractice {
  private SalaryTrackingPractice() {}

  public static double averageWithThreePasses(int[] salary) {
    requireLength(salary);
    int minimum = salary[0];
    for (int value : salary) {
      requirePositive(value);
      if (value < minimum) minimum = value;
    }
    int maximum = salary[0];
    for (int value : salary) {
      if (value > maximum) maximum = value;
    }
    long total = 0;
    for (int value : salary) total += value;
    return (double) (total - minimum - maximum) / (salary.length - 2);
  }

  public static double average(int[] salary) {
    requireLength(salary);
    requirePositive(salary[0]);
    int minimum = salary[0];
    int maximum = salary[0];
    long total = salary[0];
    for (int i = 1; i < salary.length; i++) {
      int value = salary[i];
      requirePositive(value);
      total += value;
      if (value < minimum) minimum = value;
      if (value > maximum) maximum = value;
    }
    return (double) (total - minimum - maximum) / (salary.length - 2);
  }

  private static void requireLength(int[] salary) {
    Objects.requireNonNull(salary, "salary");
    if (salary.length < 3) throw new IllegalArgumentException("two exclusions need a survivor");
  }

  private static void requirePositive(int value) {
    if (value <= 0) throw new IllegalArgumentException("salary must be positive");
  }
}
