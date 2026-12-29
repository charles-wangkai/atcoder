import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int[] A = new int[N];
      for (int i = 0; i < A.length; ++i) {
        A[i] = sc.nextInt();
      }

      System.out.println(solve(A));
    }
  }

  static String solve(int[] A) {
    int[] deltas = new int[Arrays.stream(A).max().getAsInt() + A.length + 2];
    for (int Ai : A) {
      ++deltas[0];
      --deltas[Ai];
    }

    int[] values = new int[deltas.length];
    for (int i = 0; i < values.length; ++i) {
      values[i] = ((i == 0) ? 0 : values[i - 1]) + deltas[i];
    }
    for (int i = 0; i < values.length - 1; ++i) {
      values[i + 1] += values[i] / 10;
      values[i] %= 10;
    }

    int endIndex = values.length - 1;
    while (values[endIndex] == 0) {
      --endIndex;
    }

    return new StringBuilder(
            IntStream.rangeClosed(0, endIndex)
                .map(i -> values[i])
                .mapToObj(String::valueOf)
                .collect(Collectors.joining()))
        .reverse()
        .toString();
  }
}