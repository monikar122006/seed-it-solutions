/**
 * Problem: Q0.33 - Check if Two Numbers are Equal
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
        int n1,n2;
      n1=sc.nextInt();
      n2=sc.nextInt();
      if(n1==n2)
        System.out.println("Equal");
      else
        System.out.println("Not Equal");
    }
}
