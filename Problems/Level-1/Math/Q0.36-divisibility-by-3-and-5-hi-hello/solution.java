/**
 * Problem: Q0.36 - Divisibility by 3 and 5 (Hi-Hello)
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
      if(num%3==0)
      {
        if(num%5==0)
          System.out.println("HiHello");
        else
          System.out.println("Hi");
      }
      else if(num%5==0)
      {
        if(num%3==0)
         System.out.println("HiHello");
        else
         System.out.println("Hello");
      }
    }
}
