// Assignment 1: Java Fundamentals
//
// Copy this whole file into Main.java in IntelliJ. Fill in every method
// marked TODO, then click the green arrow. The tests at the bottom print
// PASS or FAIL for each check, and a count at the end.

public class Main {

  // -------------------------------- Your Code --------------------------------

  // There are 43,560 square feet in one acre. Declare a named constant for
  // that number above this method, then return how many acres squareFeet is.
  // acres(87120) returns 2.0
  static double acres(double squareFeet) {
    // TODO
    return 0;
  }

  // Return the average of three whole-number scores, with the decimal part.
  // average(1, 2, 2) returns 1.6666666666666667, not 1.0
  static double average(int a, int b, int c) {
    // TODO
    return 0;
  }

  // Return the long side of a right triangle whose short sides are a and b:
  // the square root of a squared plus b squared. Use Math.pow and Math.sqrt.
  // hypotenuse(3, 4) returns 5.0
  static double hypotenuse(double a, double b) {
    // TODO
    return 0;
  }

  // Turn a number of minutes into hours and minutes. Use / and %.
  // hoursAndMinutes(125) returns "2h 5m"
  static String hoursAndMinutes(int minutes) {
    // TODO
    return "";
  }

  // Return the first letter of each name, uppercase, each followed by a dot.
  // initials("ada", "Lovelace") returns "A.L."
  static String initials(String first, String last) {
    // TODO
    return "";
  }

  // Return the city in uppercase, followed by how many characters it has.
  // cityReport("Boston") returns "BOSTON has 6 characters"
  static String cityReport(String city) {
    // TODO
    return "";
  }

  // Return a year of pay (12 months) as money: a dollar sign, commas, and
  // two decimal places. Use String.format.
  // annualPay(5000) returns "$60,000.00"
  static String annualPay(double monthlyPay) {
    // TODO
    return "";
  }

  // ------------------- Tests: Do Not Change Anything Below -------------------

  static void main(String[] args) {
    check("acres(87120)", 2.0, acres(87120));
    check("acres(389767)", 8.947819100091827, acres(389767));
    check("acres(43560)", 1.0, acres(43560));

    check("average(1, 2, 2)", 1.6666666666666667, average(1, 2, 2));
    check("average(90, 85, 77)", 84.0, average(90, 85, 77));
    check("average(100, 100, 99)", 99.66666666666667, average(100, 100, 99));

    check("hypotenuse(3, 4)", 5.0, hypotenuse(3, 4));
    check("hypotenuse(5, 12)", 13.0, hypotenuse(5, 12));
    check("hypotenuse(1, 1)", 1.4142135623730951, hypotenuse(1, 1));

    check("hoursAndMinutes(125)", "2h 5m", hoursAndMinutes(125));
    check("hoursAndMinutes(60)", "1h 0m", hoursAndMinutes(60));
    check("hoursAndMinutes(45)", "0h 45m", hoursAndMinutes(45));

    check("initials(\"ada\", \"Lovelace\")", "A.L.", initials("ada", "Lovelace"));
    check("initials(\"Grace\", \"hopper\")", "G.H.", initials("Grace", "hopper"));

    check("cityReport(\"Boston\")", "BOSTON has 6 characters", cityReport("Boston"));
    check("cityReport(\"Waltham\")", "WALTHAM has 7 characters", cityReport("Waltham"));
    check("cityReport(\"New York\")", "NEW YORK has 8 characters", cityReport("New York"));

    check("annualPay(5000)", "$60,000.00", annualPay(5000));
    check("annualPay(1234.5)", "$14,814.00", annualPay(1234.5));
    check("annualPay(50.25)", "$603.00", annualPay(50.25));

    System.out.println();
    System.out.println(passed + " of " + total + " tests passed");
  }

  static int passed = 0;
  static int total = 0;

  static void check(String call, String expected, String actual) {
    report(call, expected.equals(actual), "\"" + expected + "\"", "\"" + actual + "\"");
  }

  static void check(String call, double expected, double actual) {
    report(call, Math.abs(expected - actual) < 0.000001, "" + expected, "" + actual);
  }

  static void report(String call, boolean ok, String expected, String actual) {
    total++;
    if (ok) {
      passed++;
      System.out.println("PASS  " + call);
    } else {
      System.out.println("FAIL  " + call + ": expected " + expected + ", got " + actual);
    }
  }
}
