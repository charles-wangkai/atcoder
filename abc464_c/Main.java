import java.util.Arrays;
import java.util.Comparator;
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
      int[] A = new int[N];
      int[] D = new int[N];
      int[] B = new int[N];
      for (int i = 0; i < N; ++i) {
        A[i] = sc.nextInt();
        D[i] = sc.nextInt();
        B[i] = sc.nextInt();
      }

      System.out.println(solve(A, D, B, M));
    }
  }

  static String solve(int[] A, int[] D, int[] B, int M) {
    Map<Integer, Integer> colorToCount = new HashMap<>();
    for (int Ai : A) {
      updateMap(colorToCount, Ai, 1);
    }

    int[] sortedIndices =
        IntStream.range(0, D.length)
            .boxed()
            .sorted(Comparator.comparing(i -> D[i]))
            .mapToInt(Integer::intValue)
            .toArray();
    int pos = 0;

    int[] result = new int[M];
    for (int i = 0; i < result.length; ++i) {
      while (pos != sortedIndices.length && D[sortedIndices[pos]] < i + 1) {
        ++pos;
      }
      while (pos != sortedIndices.length && D[sortedIndices[pos]] == i + 1) {
        updateMap(colorToCount, A[sortedIndices[pos]], -1);
        updateMap(colorToCount, B[sortedIndices[pos]], 1);
        ++pos;
      }

      result[i] = colorToCount.size();
    }

    return Arrays.stream(result).mapToObj(String::valueOf).collect(Collectors.joining("\n"));
  }

  static void updateMap(Map<Integer, Integer> colorToCount, int color, int delta) {
    colorToCount.put(color, colorToCount.getOrDefault(color, 0) + delta);
    colorToCount.remove(color, 0);
  }
}