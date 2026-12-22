/**
 * Problem: Q0.75 - Inverted Right Triangle Star Pattern
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-22
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
      for(int i=num;i>0;i--)
        {
          for(int j=i;j>0;j--)
            System.out.print("*");
          System.out.println();
        }
    }
}
