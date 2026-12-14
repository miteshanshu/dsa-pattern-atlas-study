package atlas.math;

public final class RadixConversionDemo {
  private RadixConversionDemo() {}

  public static void main(String[] args) {
    System.out.println("83 decimal in base 7 = " + RadixConversion.toBase(83, 7));
    System.out.println("signed -26 in base 16 = " + RadixConversion.toBase(-26, 16));
    System.out.println("parse -1A in base 16 = " + RadixConversion.fromBase("-1A", 16));
    System.out.println("binary 1010011 in base 7 = " + RadixConversion.convert("1010011", 2, 7));
    System.out.println("minimum long signed hex = " + RadixConversion.toBase(Long.MIN_VALUE, 16));
    System.out.println("Base 7 official 100 = " + RadixPractice.baseSeven(100));
    System.out.println("int -1 unsigned hex = " + RadixPractice.hexByBits(-1));
    System.out.println("int zero unsigned hex = " + RadixPractice.hexByBits(0));
  }
}
