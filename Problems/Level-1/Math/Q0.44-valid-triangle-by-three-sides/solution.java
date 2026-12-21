/**
 * Problem: Q0.44 - Valid Triangle by Three Sides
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
        int l1,l2,l3;
      l1=sc.nextInt();
      l2=sc.nextInt();
      l3=sc.nextInt();
      if((l1+l2>l3)&&(l2+l3>l1)&&(l1+l3>l2)) 
        System.out.println("Valid");
      else
        System.out.println("Not Valid");
        
    }
}
