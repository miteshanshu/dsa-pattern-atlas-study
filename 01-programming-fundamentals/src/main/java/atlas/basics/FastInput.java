package atlas.basics;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/** ASCII-whitespace signed-int parser. This object borrows its input stream. */
public final class FastInput {
  private final InputStream input;
  private final byte[] buffer = new byte[8192];
  private int position = 0, limit = 0;

  public FastInput(InputStream input) {
    this.input = Objects.requireNonNull(input, "input");
  }

  private int read() throws IOException {
    if (position >= limit) {
      limit = input.read(buffer);
      position = 0;
      if (limit < 0) return -1;
    }
    return buffer[position++] & 255;
  }

  private static boolean whitespace(int c) {
    return c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == 11;
  }

  /** Return null only at EOF before a token. Malformed or out-of-range tokens fail. */
  public Integer nextInt() throws IOException {
    int c;
    do {
      c = read();
    } while (c != -1 && whitespace(c));
    if (c == -1) return null;
    boolean negative = c == '-';
    if (c == '-' || c == '+') c = read();
    if (c < '0' || c > '9') throw new IllegalArgumentException("Expected integer digit");
    // Accumulate negatively because MIN_VALUE has no positive int counterpart.
    int bound = negative ? Integer.MIN_VALUE : -Integer.MAX_VALUE;
    int multiplyBound = bound / 10, result = 0;
    while (c != -1 && !whitespace(c)) {
      if (c < '0' || c > '9') throw new IllegalArgumentException("Invalid integer character");
      int digit = c - '0';
      if (result < multiplyBound) throw new IllegalArgumentException("Integer overflow");
      result *= 10;
      if (result < bound + digit) throw new IllegalArgumentException("Integer overflow");
      result -= digit;
      c = read();
    }
    return negative ? result : -result;
  }

  public int requiredInt() throws IOException {
    Integer value = nextInt();
    if (value == null) throw new IllegalArgumentException("Missing integer");
    return value;
  }

  /** First token is test-count. Each test is n followed by n values. State resets each case. */
  public static long[] caseSums(InputStream input) throws IOException {
    FastInput in = new FastInput(input);
    int tests = in.requiredInt();
    if (tests < 0) throw new IllegalArgumentException("Negative test count");
    long[] result = new long[tests];
    for (int t = 0; t < tests; t++) {
      int n = in.requiredInt();
      if (n < 0) throw new IllegalArgumentException("Negative length");
      long total = 0;
      for (int i = 0; i < n; i++) total += in.requiredInt();
      result[t] = total;
    }
    return result;
  }
}
