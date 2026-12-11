import java.math.BigInteger;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int A = sc.nextInt();
      int B = sc.nextInt();

      System.out.println(solve(A, B));
    }
  }

  static int solve(int A, int B) {
    if (B >= 2 * A) {
      return -1;
    }

    BigInteger total = BigInteger.ZERO;
    BigInteger current = BigInteger.valueOf(A);
    BigInteger target = BigInteger.valueOf(B);
    int count = 0;
    while (true) {
      ++count;

      total = total.add(current);
      if (total.compareTo(target) >= 0) {
        return count;
      }

      total = total.multiply(BigInteger.TWO);
      target = target.multiply(BigInteger.TWO);
    }
  }
}