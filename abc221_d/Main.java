import java.util.Arrays;
import java.util.Scanner;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      int[] A = new int[N];
      int[] B = new int[N];
      for (int i = 0; i < N; ++i) {
        A[i] = sc.nextInt();
        B[i] = sc.nextInt();
      }

      System.out.println(solve(A, B));
    }
  }

  static String solve(int[] A, int[] B) {
    int N = A.length;

    SortedMap<Integer, Integer> dayToDelta = new TreeMap<>();
    for (int i = 0; i < A.length; ++i) {
      updateMap(dayToDelta, A[i], 1);
      updateMap(dayToDelta, A[i] + B[i], -1);
    }

    long[] result = new long[N];
    int playerNum = 0;
    int prevDay = Integer.MIN_VALUE;
    for (int day : dayToDelta.keySet()) {
      if (playerNum != 0) {
        result[playerNum - 1] += day - prevDay;
      }

      playerNum += dayToDelta.get(day);

      prevDay = day;
    }

    return Arrays.stream(result).mapToObj(String::valueOf).collect(Collectors.joining(" "));
  }

  static void updateMap(SortedMap<Integer, Integer> dayToDelta, int day, int diff) {
    dayToDelta.put(day, dayToDelta.getOrDefault(day, 0) + diff);
    dayToDelta.remove(day, 0);
  }
}