import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int K = sc.nextInt();
      int[] A = new int[N];
      for (int i = 0; i < A.length; ++i) {
        A[i] = sc.nextInt();
      }

      System.out.println(solve(A, K));
    }
  }

  static int solve(int[] A, int K) {
    int[] values = Arrays.stream(A).flatMap(x -> IntStream.of(x % K, x % K + K)).sorted().toArray();

    return IntStream.rangeClosed(0, values.length - A.length)
        .map(i -> values[i + A.length - 1] - values[i])
        .min()
        .getAsInt();
  }
}