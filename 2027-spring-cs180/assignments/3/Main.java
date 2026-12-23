// Assignment 3: Loops and Files
//
// Copy this whole file into Main.java in IntelliJ. Fill in every method
// marked TODO, then click the green arrow. The tests at the bottom print
// PASS or FAIL for each check, and a count at the end.
//
// The tests write two files, missions.txt and two-missions.txt, into your
// project folder before they call your methods. Each file looks like this:
//
//   2            <- how many missions follow
//   Apollo 11    <- mission name (may contain spaces)
//   3            <- astronauts
//   195.3        <- hours
//   true         <- successful
//   Gemini 4
//   2
//   97.3
//   true

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

  // -------------------------------- Your Code --------------------------------

  // Return how many vowels (a, e, i, o, u, in either case) the text has.
  // countVowels("Grace Hopper") returns 4
  static int countVowels(String text) {
    // TODO
    return -1;
  }

  // Return the sum of the digits of n, for n of 0 or more. Use % 10 to get the
  // last digit and / 10 to drop it, in a loop.
  // digitSum(1234) returns 10
  static int digitSum(int n) {
    // TODO
    return -1;
  }

  // Return true if n is prime: greater than 1, and divisible by no number from
  // 2 to n - 1.
  // isPrime(7) returns true; isPrime(9) returns false
  static boolean isPrime(int n) {
    // TODO
    return false;
  }

  // Return a triangle of stars with the given number of rows, each row ending
  // in "\n". Use nested loops.
  // stars(3) returns "*\n**\n***\n"
  static String stars(int rows) {
    // TODO
    return "";
  }

  // Read the mission file and return the total hours of all its missions.
  // totalHours("two-missions.txt") returns 292.6
  static double totalHours(String fileName) throws IOException {
    // TODO
    return -1;
  }

  // Read the mission file and return how many missions were successful.
  // successCount("two-missions.txt") returns 2
  static int successCount(String fileName) throws IOException {
    // TODO
    return -1;
  }

  // Read the mission file and return the name of the longest mission (the most
  // hours). If two tie, return the first one.
  // longestMission("two-missions.txt") returns "Apollo 11"
  static String longestMission(String fileName) throws IOException {
    // TODO
    return "";
  }

  // Read the mission file at inFile and write a report to outFile: one line per
  // mission, written with
  //   printf("%-10s %2d %6.1f %s%n", name, astronauts, hours, success)
  // where success is printed as "Yes" or "No", then a last line
  //   printf("Total hours: %.1f%n", total)
  // For two-missions.txt, outFile should hold:
  //   Apollo 11   3  195.3 Yes
  //   Gemini 4    2   97.3 Yes
  //   Total hours: 292.6
  static void writeReport(String inFile, String outFile) throws IOException {
    // TODO
  }

  // ------------------- Tests: Do Not Change Anything Below -------------------

  static void main(String[] args) throws IOException {
    writeTestFiles();

    check("countVowels(\"Grace Hopper\")", 4, countVowels("Grace Hopper"));
    check("countVowels(\"AEIOU aeiou\")", 10, countVowels("AEIOU aeiou"));
    check("countVowels(\"rhythm\")", 0, countVowels("rhythm"));

    check("digitSum(1234)", 10, digitSum(1234));
    check("digitSum(9)", 9, digitSum(9));
    check("digitSum(0)", 0, digitSum(0));

    check("isPrime(7)", true, isPrime(7));
    check("isPrime(2)", true, isPrime(2));
    check("isPrime(9)", false, isPrime(9));
    check("isPrime(1)", false, isPrime(1));

    check("stars(3)", "*\n**\n***\n", stars(3));
    check("stars(1)", "*\n", stars(1));

    check("totalHours(\"two-missions.txt\")", 292.6, totalHours("two-missions.txt"));
    check("totalHours(\"missions.txt\")", 1929.6, totalHours("missions.txt"));
    check("successCount(\"two-missions.txt\")", 2, successCount("two-missions.txt"));
    check("successCount(\"missions.txt\")", 6, successCount("missions.txt"));
    check("longestMission(\"two-missions.txt\")", "Apollo 11", longestMission("two-missions.txt"));
    check("longestMission(\"missions.txt\")", "Artemis I", longestMission("missions.txt"));

    writeReport("two-missions.txt", "two-report.txt");
    check(
        "writeReport(\"two-missions.txt\", ...)",
        "Apollo 11   3  195.3 Yes\nGemini 4    2   97.3 Yes\nTotal hours: 292.6\n",
        readFile("two-report.txt"));
    writeReport("missions.txt", "report.txt");
    check(
        "writeReport(\"missions.txt\", ...)",
        "Apollo 11   3  195.3 Yes\n"
            + "Gemini 4    2   97.3 Yes\n"
            + "Apollo 13   3  142.9 No\n"
            + "Artemis I   0  613.0 Yes\n"
            + "Apollo 12   3  244.6 Yes\n"
            + "Apollo 15   3  295.2 Yes\n"
            + "Gemini 7    2  330.6 Yes\n"
            + "Gemini 8    2   10.7 No\n"
            + "Total hours: 1929.6\n",
        readFile("report.txt"));

    System.out.println();
    System.out.println(passed + " of " + total + " tests passed");
  }

  static void writeTestFiles() throws IOException {
    PrintWriter two = new PrintWriter("two-missions.txt");
    two.print("2\nApollo 11\n3\n195.3\ntrue\nGemini 4\n2\n97.3\ntrue\n");
    two.close();
    PrintWriter all = new PrintWriter("missions.txt");
    all.print("8\nApollo 11\n3\n195.3\ntrue\nGemini 4\n2\n97.3\ntrue\n");
    all.print("Apollo 13\n3\n142.9\nfalse\nArtemis I\n0\n613.0\ntrue\n");
    all.print("Apollo 12\n3\n244.6\ntrue\nApollo 15\n3\n295.2\ntrue\n");
    all.print("Gemini 7\n2\n330.6\ntrue\nGemini 8\n2\n10.7\nfalse\n");
    all.close();
    new PrintWriter("two-report.txt").close();
    new PrintWriter("report.txt").close();
  }

  static String readFile(String fileName) throws IOException {
    Scanner in = new Scanner(new File(fileName));
    String text = "";
    while (in.hasNextLine()) {
      text += in.nextLine() + "\n";
    }
    in.close();
    return text;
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
    total++;
    if (Math.abs(expected - actual) < 0.000001) {
      passed++;
      System.out.println("PASS  " + call);
    } else {
      System.out.println("FAIL  " + call + ": expected " + expected + ", got " + actual);
    }
  }

  static String show(Object value) {
    if (value instanceof String) {
      return "\"" + ((String) value).replace("\n", "\\n") + "\"";
    }
    return "" + value;
  }
}
