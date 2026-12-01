import static java.util.Map.entry;

import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
  static final Map<Character, String> LETTER_TO_STRING =
      Map.ofEntries(entry('A', "Alpha"), entry('B', "Bravo"), entry('C', "Charlie"));

  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      sc.nextInt();
      String S = sc.next();

      System.out.println(solve(S));
    }
  }

  static String solve(String S) {
    return S.chars().mapToObj(c -> LETTER_TO_STRING.get((char) c)).collect(Collectors.joining(" "));
  }
}