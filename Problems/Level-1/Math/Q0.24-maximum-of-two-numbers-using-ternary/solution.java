/**
 * Problem: Q0.24 - Maximum of Two Numbers using Ternary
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
        int num1,num2;
      num1=sc.nextInt();
      num2=sc.nextInt();
      System.out.println((num1>num2)?num1:num2);
    }
}
