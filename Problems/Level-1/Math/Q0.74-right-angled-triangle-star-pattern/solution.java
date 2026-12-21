/**
 * Problem: Q0.74 - Right Angled Triangle Star Pattern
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
        int num=sc.nextInt();
      for(int i=1;i<=num;i++)
        {
          for(int j=1;j<=i;j++)
            System.out.print("*");
          System.out.println();
        }
    }
}
