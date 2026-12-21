/**
 * Problem: Q0.45 - Check Vowel or Consonant
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-21
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char w=sc.next().charAt(0);
      if(w=='a'||w=='A'||w=='e'||w=='E'||w=='i'||w=='I'||w=='o'||w=='O'||w=='u'||w=='U')
        System.out.println("Vowel");
      else
        System.out.println("Consonant");
    }
}
