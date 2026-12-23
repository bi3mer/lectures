// Assignment 6: Objects
//
// Copy this whole file into Main.java in IntelliJ. Fill in every method and
// constructor marked TODO, then click the green arrow. The tests at the
// bottom print PASS or FAIL for each check, and a count at the end.
//
// This file holds four classes. In a bigger project each would get its own
// file; here they share one so you paste a single file.

import java.util.ArrayList;
import java.util.Random;

public class Main {

  // -------------------------------- Your Code --------------------------------

  // Return whichever song is longer. If they are the same length, return a.
  // longerOf(shortSong, longSong) returns longSong
  static Song longerOf(Song a, Song b) {
    // TODO
    return null;
  }

  // ------------------- Tests: Do Not Change Anything Below -------------------

  static void main(String[] args) {
    Die d6 = new Die(6);
    check("new Die(6).getSides()", 6, d6.getSides());
    boolean inRange = true;
    boolean[] seen = new boolean[7];
    for (int i = 0; i < 1000; i++) {
      int value = d6.roll();
      if (value < 1 || value > 6 || value != d6.getValue()) {
        inRange = false;
      } else {
        seen[value] = true;
      }
    }
    check("1000 rolls of a Die(6) are 1 to 6, and getValue matches", true, inRange);
    check("1000 rolls of a Die(6) include a 1 and a 6", true, seen[1] && seen[6]);
    Die d20 = new Die(20);
    boolean sawTwenty = false;
    for (int i = 0; i < 1000; i++) {
      if (d20.roll() == 20) {
        sawTwenty = true;
      }
    }
    check("1000 rolls of a Die(20) include a 20", true, sawTwenty);

    Song one = new Song("Respect", "Aretha Franklin", 147);
    Song two = new Song("Bohemian Rhapsody", "Queen", 355);
    Song again = new Song("Respect", "Aretha Franklin", 147);
    check("one.getTitle()", "Respect", one.getTitle());
    check("two.getSeconds()", 355, two.getSeconds());
    check("one.toString()", "Respect by Aretha Franklin (2:27)", "" + one);
    check(
        "new Song(\"Short\", \"Band\", 65).toString()",
        "Short by Band (1:05)",
        "" + new Song("Short", "Band", 65));
    check("one.equals(again)", true, one.equals(again));
    check("one.equals(two)", false, one.equals(two));

    check("longerOf(one, two)", "Bohemian Rhapsody", title(longerOf(one, two)));
    check("longerOf(one, again)", true, longerOf(one, again) == one);

    Playlist mix = new Playlist("Road Trip");
    check("an empty playlist's longest()", "null", title(mix.longest()));
    check("mix.add(one)", true, mix.add(one));
    check("mix.add(two)", true, mix.add(two));
    check("mix.add(again), a repeat", false, mix.add(again));
    mix.add(new Song("Hey Ya!", "OutKast", 235));
    mix.add(new Song("Killer Queen", "Queen", 180));
    check("mix.count()", 4, mix.count());
    check("mix.totalSeconds()", 917, mix.totalSeconds());
    check("mix.longest()", "Bohemian Rhapsody", title(mix.longest()));
    check("mix.removeArtist(\"Queen\")", 2, mix.removeArtist("Queen"));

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

  static String title(Song song) {
    return song == null ? "null" : song.getTitle();
  }
}

// --------------------------- Your Code: Die Class ----------------------------

// A die with a number of sides. roll() picks a new value from 1 to sides.
class Die {
  private int sides;
  private int value;
  private Random random = new Random();

  // Store the number of sides, then roll once so the die has a value.
  Die(int sides) {
    // TODO
  }

  // Set value to a random number from 1 to sides, and return it.
  int roll() {
    // TODO
    return 0;
  }

  int getSides() {
    // TODO
    return 0;
  }

  int getValue() {
    // TODO
    return 0;
  }
}

// --------------------------- Your Code: Song Class ---------------------------

// A song with a title, an artist, and a length in seconds.
class Song {
  private String title;
  private String artist;
  private int seconds;

  Song(String title, String artist, int seconds) {
    // TODO
  }

  String getTitle() {
    // TODO
    return "";
  }

  String getArtist() {
    // TODO
    return "";
  }

  int getSeconds() {
    // TODO
    return 0;
  }

  // Return "Title by Artist (m:ss)", with the seconds always two digits.
  // A 147-second song returns "Respect by Aretha Franklin (2:27)"
  @Override
  public String toString() {
    // TODO
    return "";
  }

  // Two songs are equal when their titles and artists match.
  boolean equals(Song other) {
    // TODO
    return false;
  }
}

// ------------------------- Your Code: Playlist Class -------------------------

// A named playlist that holds songs, with no song in it twice.
class Playlist {
  private String name;
  private ArrayList<Song> songs = new ArrayList<>();

  Playlist(String name) {
    // TODO
  }

  // Add the song and return true, unless an equal song is already in the
  // list; then add nothing and return false.
  boolean add(Song song) {
    // TODO
    return false;
  }

  // Return how many songs the playlist holds.
  int count() {
    // TODO
    return 0;
  }

  // Return the total length of every song, in seconds.
  int totalSeconds() {
    // TODO
    return 0;
  }

  // Return the longest song (the first, if two tie), or null if empty.
  Song longest() {
    // TODO
    return new Song("", "", 0);
  }

  // Remove every song by this artist. Return how many were removed.
  int removeArtist(String artist) {
    // TODO
    return 0;
  }
}
