import static java.util.Map.entry;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
  static final Map<String, Operation> SYMBOL_TO_OPERATION =
      Map.ofEntries(entry("AND", (x, y) -> x && y), entry("OR", (x, y) -> x || y));

  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      int N = sc.nextInt();
      String[] S = new String[N];
      for (int i = 0; i < S.length; ++i) {
        S[i] = sc.next();
      }

      System.out.println(solve(S));
    }
  }

  static long solve(String[] S) {
    Map<Boolean, Long> dp = Map.ofEntries(entry(false, 1L), entry(true, 1L));
    for (String symbol : S) {
      Map<Boolean, Long> nextDp = new HashMap<>();
      for (boolean acc : dp.keySet()) {
        for (boolean value : new boolean[] {false, true}) {
          boolean nextAcc = SYMBOL_TO_OPERATION.get(symbol).operate(acc, value);
          nextDp.put(nextAcc, nextDp.getOrDefault(nextAcc, 0L) + dp.get(acc));
        }
      }

      dp = nextDp;
    }

    return dp.getOrDefault(true, 0L);
  }

  interface Operation {
    boolean operate(boolean x, boolean y);
  }
}