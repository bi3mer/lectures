// Assignment 2: Decision Structures
//
// Copy this whole file into Main.java in IntelliJ. Fill in every method
// marked TODO, then click the green arrow. The tests at the bottom print
// PASS or FAIL for each check, and a count at the end.

public class Main {

  // -------------------------------- Your Code --------------------------------

  // Return the discount percent for a membership level, in any case:
  // regular is 5, gold is 10, and platinum is 15. Return -1 for anything else.
  // discountPercent("GoLd") returns 10
  static int discountPercent(String membership) {
    // TODO
    return 0;
  }

  // Return true if the last name comes before the letter M in dictionary
  // order, ignoring case. Use compareToIgnoreCase.
  // earlyAlphabet("Anderson") returns true; earlyAlphabet("Miller") returns false
  static boolean earlyAlphabet(String lastName) {
    // TODO
    return false;
  }

  // Return the ticket price in dollars. Use a switch on the event type (in any
  // case), with an if/else-if on age inside each case:
  //   concert: under 18 is 25, 18 to 64 is 50, 65 or older is 35
  //   sports:  under 18 is 20, 18 to 64 is 45, 65 or older is 30
  //   theater: under 18 is 15, 18 to 64 is 40, 65 or older is 25
  // Return -1 for any other event type.
  // ticketPrice("SPORTS", 70) returns 30
  static int ticketPrice(String event, int age) {
    // TODO
    return 0;
  }

  // Return the letter grade: A for 90 to 100, B for 80 to 89, C for 70 to 79,
  // D for 60 to 69, and F below 60. Return "Invalid" below 0 or above 100.
  // letterGrade(85) returns "B"
  static String letterGrade(int score) {
    // TODO
    return "";
  }

  // A person can vote if they are at least 18, a citizen, and registered.
  // canVote(18, true, true) returns true
  static boolean canVote(int age, boolean citizen, boolean registered) {
    // TODO
    return false;
  }

  // Return the season of a month name, in any case: December, January, and
  // February are "winter"; March, April, and May are "spring"; June, July, and
  // August are "summer"; September, October, and November are "fall".
  // Return "unknown" for anything else. Use a switch.
  // season("april") returns "spring"
  static String season(String month) {
    // TODO
    return "";
  }

  // ------------------- Tests: Do Not Change Anything Below -------------------

  static void main(String[] args) {
    check("discountPercent(\"GoLd\")", 10, discountPercent("GoLd"));
    check("discountPercent(\"PLATINUM\")", 15, discountPercent("PLATINUM"));
    check("discountPercent(\"silver\")", -1, discountPercent("silver"));

    check("earlyAlphabet(\"Anderson\")", true, earlyAlphabet("Anderson"));
    check("earlyAlphabet(\"Miller\")", false, earlyAlphabet("Miller"));
    check("earlyAlphabet(\"lee\")", true, earlyAlphabet("lee"));

    check("ticketPrice(\"concert\", 17)", 25, ticketPrice("concert", 17));
    check("ticketPrice(\"SPORTS\", 70)", 30, ticketPrice("SPORTS", 70));
    check("ticketPrice(\"Theater\", 30)", 40, ticketPrice("Theater", 30));
    check("ticketPrice(\"concert\", 64)", 50, ticketPrice("concert", 64));
    check("ticketPrice(\"movie\", 30)", -1, ticketPrice("movie", 30));

    check("letterGrade(95)", "A", letterGrade(95));
    check("letterGrade(80)", "B", letterGrade(80));
    check("letterGrade(59)", "F", letterGrade(59));
    check("letterGrade(101)", "Invalid", letterGrade(101));

    check("canVote(18, true, true)", true, canVote(18, true, true));
    check("canVote(30, true, false)", false, canVote(30, true, false));

    check("season(\"april\")", "spring", season("april"));
    check("season(\"DECEMBER\")", "winter", season("DECEMBER"));
    check("season(\"Smarch\")", "unknown", season("Smarch"));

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

  static String show(Object value) {
    if (value instanceof String) {
      return "\"" + value + "\"";
    }
    return "" + value;
  }
}
