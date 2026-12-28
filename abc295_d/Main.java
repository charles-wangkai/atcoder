import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      String S = sc.next();

      System.out.println(solve(S));
    }
  }

  static long solve(String S) {
    Map<Integer, Integer> maskToCount = new HashMap<>();
    maskToCount.put(0, 1);

    long result = 0;
    int mask = 0;
    for (char c : S.toCharArray()) {
      mask ^= 1 << (c - '0');
      result += maskToCount.getOrDefault(mask, 0);
      maskToCount.put(mask, maskToCount.getOrDefault(mask, 0) + 1);
    }

    return result;
  }
}