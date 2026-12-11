import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int M = sc.nextInt();
      int[] X = new int[N];
      for (int i = 0; i < X.length; ++i) {
        X[i] = sc.nextInt();
      }
      int[] C = new int[M];
      int[] Y = new int[M];
      for (int i = 0; i < M; ++i) {
        C[i] = sc.nextInt();
        Y[i] = sc.nextInt();
      }

      System.out.println(solve(X, C, Y));
    }
  }

  static long solve(int[] X, int[] C, int[] Y) {
    Map<Integer, Integer> countToBonus =
        IntStream.range(0, C.length).boxed().collect(Collectors.toMap(i -> C[i], i -> Y[i]));

    Map<Integer, Long> dp = Map.of(0, 0L);
    for (int Xi : X) {
      Map<Integer, Long> nextDp = new HashMap<>();
      for (int count : dp.keySet()) {
        update(nextDp, 0, dp.get(count));
        update(nextDp, count + 1, dp.get(count) + Xi + countToBonus.getOrDefault(count + 1, 0));
      }

      dp = nextDp;
    }

    return dp.values().stream().mapToLong(Long::longValue).max().getAsLong();
  }

  static void update(Map<Integer, Long> nextDp, int nextCount, long nextAmount) {
    nextDp.put(nextCount, Math.max(nextDp.getOrDefault(nextCount, Long.MIN_VALUE), nextAmount));
  }
}