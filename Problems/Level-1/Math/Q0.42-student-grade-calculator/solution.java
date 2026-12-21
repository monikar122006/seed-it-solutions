/**
 * Problem: Q0.42 - Student Grade Calculator
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-21
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m=sc.nextInt();
      if(m>=91)
        System.out.println("Grade A");
      else if(m>=76&&m<=90)
        System.out.println("Grade B");
      else if(m>=61&&m<=75)
        System.out.println("Grade C");
      else if(m<=60)
        System.out.println("Grade D");
    }
}
