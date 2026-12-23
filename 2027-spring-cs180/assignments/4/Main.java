// Assignment 4: Methods and Characters
//
// Copy this whole file into Main.java in IntelliJ. Fill in every method
// marked TODO, then click the green arrow. The tests at the bottom print
// PASS or FAIL for each check, and a count at the end.

public class Main {

  // -------------------------------- Your Code --------------------------------

  // Return the hourly parking rate for a vehicle type, in any case: car is
  // 3.50, suv is 5.00, and truck is 6.50. Return -1 for anything else.
  // Use a switch.
  // hourlyRate("SUV") returns 5.0
  static double hourlyRate(String vehicleType) {
    // TODO
    return 0;
  }

  // Return the parking fee: the hourly rate times the hours, with 10% off
  // when the vehicle stays more than 8 hours. Call hourlyRate to get the
  // rate. Return -1 if the vehicle type is unknown.
  // parkingFee("suv", 10) returns 45.0
  static double parkingFee(String vehicleType, int hours) {
    // TODO
    return 0;
  }

  // Return the points for a roll of two dice:
  //   a total of 7 scores 10, and a total of 11 scores 15;
  //   otherwise doubles score twice the total;
  //   otherwise a total under 5 scores -5;
  //   otherwise the total is the score.
  // Use a switch on the total and an if for doubles.
  // treasureScore(3, 3) returns 12
  static int treasureScore(int dice1, int dice2) {
    // TODO
    return 0;
  }

  // Return how many uppercase letters the text has.
  // countUppercase("Grace Hopper") returns 2
  static int countUppercase(String text) {
    // TODO
    return -1;
  }

  // Return the word with its first letter uppercase and the rest lowercase.
  // Use Character.toUpperCase and Character.toLowerCase.
  // capitalize("aDA") returns "Ada"
  static String capitalize(String word) {
    // TODO
    return "";
  }

  // A username is valid when it has 3 to 12 characters, starts with a letter,
  // and has only letters, digits, and underscores.
  // isValidUsername("ada_92") returns true; isValidUsername("9lives") returns false
  static boolean isValidUsername(String name) {
    // TODO
    return false;
  }

  // ------------------- Tests: Do Not Change Anything Below -------------------

  static void main(String[] args) {
    check("hourlyRate(\"Car\")", 3.5, hourlyRate("Car"));
    check("hourlyRate(\"SUV\")", 5.0, hourlyRate("SUV"));
    check("hourlyRate(\"truck\")", 6.5, hourlyRate("truck"));
    check("hourlyRate(\"bike\")", -1.0, hourlyRate("bike"));

    check("parkingFee(\"car\", 4)", 14.0, parkingFee("car", 4));
    check("parkingFee(\"suv\", 10)", 45.0, parkingFee("suv", 10));
    check("parkingFee(\"Truck\", 8)", 52.0, parkingFee("Truck", 8));
    check("parkingFee(\"boat\", 3)", -1.0, parkingFee("boat", 3));

    check("treasureScore(3, 4)", 10, treasureScore(3, 4));
    check("treasureScore(5, 6)", 15, treasureScore(5, 6));
    check("treasureScore(3, 3)", 12, treasureScore(3, 3));
    check("treasureScore(1, 2)", -5, treasureScore(1, 2));
    check("treasureScore(4, 5)", 9, treasureScore(4, 5));

    check("countUppercase(\"Grace Hopper\")", 2, countUppercase("Grace Hopper"));
    check("countUppercase(\"ada\")", 0, countUppercase("ada"));

    check("capitalize(\"aDA\")", "Ada", capitalize("aDA"));
    check("capitalize(\"LOVELACE\")", "Lovelace", capitalize("LOVELACE"));

    check("isValidUsername(\"ada_92\")", true, isValidUsername("ada_92"));
    check("isValidUsername(\"Grace\")", true, isValidUsername("Grace"));
    check("isValidUsername(\"9lives\")", false, isValidUsername("9lives"));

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
}
