import java.math.BigInteger;
import java.util.Scanner;

public class Main {
  static final int BIT_NUM = 60;
  static final ModInt MOD_INT = new ModInt(1_000_000_007);

  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      long[] A = new long[N];
      for (int i = 0; i < A.length; ++i) {
        A[i] = sc.nextLong();
      }

      System.out.println(solve(A));
    }
  }

  static int solve(long[] A) {
    int result = 0;
    int[][] counts = new int[BIT_NUM][2];
    for (long Ai : A) {
      for (int b = 0; b < BIT_NUM; ++b) {
        result =
            MOD_INT.addMod(
                result,
                MOD_INT.multiplyMod(counts[b][1 - (int) ((Ai >> b) & 1)], MOD_INT.mod(1L << b)));
      }

      for (int b = 0; b < BIT_NUM; ++b) {
        ++counts[b][(int) ((Ai >> b) & 1)];
      }
    }

    return result;
  }
}

class ModInt {
  int modulus;

  ModInt(int modulus) {
    this.modulus = modulus;
  }

  int mod(long x) {
    return Math.floorMod(x, modulus);
  }

  int modInv(int x) {
    return BigInteger.valueOf(x).modInverse(BigInteger.valueOf(modulus)).intValue();
  }

  int addMod(int x, int y) {
    return mod(x + y);
  }

  int multiplyMod(int x, int y) {
    return mod((long) x * y);
  }

  int divideMod(int x, int y) {
    return multiplyMod(x, modInv(y));
  }

  int powMod(int base, long exponent) {
    if (exponent == 0) {
      return 1;
    }

    return multiplyMod(
        (exponent % 2 == 0) ? 1 : base, powMod(multiplyMod(base, base), exponent / 2));
  }
}
