/**
 * Problem: Q0.68 - Sum of Proper Divisors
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
      int sum=0;
      for(int i=1;i<=num;i++)
        if(num%i==0)
          sum+=i;
      System.out.println(sum);
    }
}
