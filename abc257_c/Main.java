import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      String S = sc.next();
      int[] W = new int[N];
      for (int i = 0; i < W.length; ++i) {
        W[i] = sc.nextInt();
      }

      System.out.println(solve(S, W));
    }
  }

  static int solve(String S, int[] W) {
    int[] sortedIndices =
        IntStream.range(0, W.length)
            .boxed()
            .sorted(Comparator.comparing(i -> W[i]))
            .mapToInt(Integer::intValue)
            .toArray();

    int leftZeroCount = 0;
    int rightOneCount = (int) S.chars().filter(c -> c == '1').count();

    int result = rightOneCount;
    int pos = 0;
    while (pos != sortedIndices.length) {
      int weight = W[sortedIndices[pos]];

      while (pos != sortedIndices.length && W[sortedIndices[pos]] == weight) {
        if (S.charAt(sortedIndices[pos]) == '0') {
          ++leftZeroCount;
        } else {
          --rightOneCount;
        }

        ++pos;
      }

      result = Math.max(result, leftZeroCount + rightOneCount);
    }

    return result;
  }
}