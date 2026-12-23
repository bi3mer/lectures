// Assignment 5: Arrays and ArrayLists
//
// Copy this whole file into Main.java in IntelliJ. Fill in every method
// marked TODO, then click the green arrow. The tests at the bottom print
// PASS or FAIL for each check, and a count at the end.

import java.util.ArrayList;
import java.util.Arrays;

public class Main {

  // -------------------------------- Your Code --------------------------------

  // Return the average of the values. Return 0 if there are no values.
  // average({72, 95, 88}) returns 85.0
  static double average(int[] values) {
    // TODO
    return -1;
  }

  // Return how many values are greater than limit.
  // countAbove({5, 10, 15, 20}, 10) returns 2
  static int countAbove(int[] values, int limit) {
    // TODO
    return -1;
  }

  // Return the index of the largest value; if it appears more than once, the
  // first one. Return -1 if there are no values.
  // indexOfMax({3, 9, 2, 9}) returns 1
  static int indexOfMax(int[] values) {
    // TODO
    return -2;
  }

  // Return a new list of the words with at least minLength letters, in their
  // original order. Do not change words.
  // getLongWords([tree, a, forest, pines], 5) returns [forest, pines]
  static ArrayList<String> getLongWords(ArrayList<String> words, int minLength) {
    // TODO
    return null;
  }

  // Remove every negative number from the list itself. Return nothing.
  // [3, -1, -2, 4, -5] becomes [3, 4]
  static void removeNegatives(ArrayList<Integer> numbers) {
    // TODO
  }

  // Return a new array with the values in reverse order. Do not change values.
  // reverse({1, 2, 3}) returns {3, 2, 1}
  static int[] reverse(int[] values) {
    // TODO
    return null;
  }

  // ------------------- Tests: Do Not Change Anything Below -------------------

  static void main(String[] args) {
    check("average({72, 95, 88})", 85.0, average(new int[] {72, 95, 88}));
    check("average({1, 2})", 1.5, average(new int[] {1, 2}));
    check("average({-4, 4, 10})", 10.0 / 3, average(new int[] {-4, 4, 10}));
    check("average({})", 0.0, average(new int[] {}));

    check("countAbove({5, 10, 15, 20}, 10)", 2, countAbove(new int[] {5, 10, 15, 20}, 10));
    check("countAbove({3, 3, 3}, 2)", 3, countAbove(new int[] {3, 3, 3}, 2));
    check("countAbove({1, 2}, 5)", 0, countAbove(new int[] {1, 2}, 5));
    check("countAbove({}, 3)", 0, countAbove(new int[] {}, 3));

    check("indexOfMax({3, 9, 2, 9})", 1, indexOfMax(new int[] {3, 9, 2, 9}));
    check("indexOfMax({-5, -2, -8})", 1, indexOfMax(new int[] {-5, -2, -8}));
    check("indexOfMax({})", -1, indexOfMax(new int[] {}));

    ArrayList<String> words = list("tree", "a", "forest", "pines");
    check(
        "getLongWords([tree, a, forest, pines], 5)",
        "[forest, pines]",
        text(getLongWords(words, 5)));
    check("getLongWords([abc, ab], 3)", "[abc]", text(getLongWords(list("abc", "ab"), 3)));
    check("getLongWords([hi], 3)", "[]", text(getLongWords(list("hi"), 3)));

    ArrayList<Integer> numbers = list(3, -1, -2, 4, -5);
    removeNegatives(numbers);
    check("removeNegatives([3, -1, -2, 4, -5])", "[3, 4]", text(numbers));
    ArrayList<Integer> allNegative = list(-1, -1);
    removeNegatives(allNegative);
    check("removeNegatives([-1, -1])", "[]", text(allNegative));

    int[] original = {1, 2, 3};
    int[] reversed = reverse(original);
    check("reverse({1, 2, 3})", "[3, 2, 1]", text(reversed));
    check(
        "reverse({1, 2, 3}) left the original alone",
        "[1, 2, 3]",
        reversed == null ? "not run" : Arrays.toString(original));
    check("reverse({7, 8})", "[8, 7]", text(reverse(new int[] {7, 8})));
    check("reverse({})", "[]", text(reverse(new int[] {})));

    System.out.println();
    System.out.println(passed + " of " + total + " tests passed");
  }

  static int passed = 0;
  static int total = 0;

  static void check(String call, Object expected, Object actual) {
    total++;
    if (expected.equals(actual)) {
      passed++;
      System.out.println("PASS  " + call);
    } else {
      System.out.println(
          "FAIL  " + call + ": expected " + show(expected) + ", got " + show(actual));
    }
  }

  static void check(String call, int expected, int actual) {
    check(call, (Object) expected, (Object) actual);
  }

  static void check(String call, double expected, double actual) {
    if (Math.abs(expected - actual) < 1e-6) {
      check(call, (Object) expected, (Object) expected);
    } else {
      check(call, (Object) expected, (Object) actual);
    }
  }

  static String show(Object value) {
    if (value instanceof String) {
      return "\"" + value + "\"";
    }
    return "" + value;
  }

  static String text(int[] values) {
    return values == null ? "null" : Arrays.toString(values);
  }

  static String text(ArrayList<?> values) {
    return values == null ? "null" : values.toString();
  }

  @SafeVarargs
  static <T> ArrayList<T> list(T... values) {
    return new ArrayList<>(Arrays.asList(values));
  }
}
