/**
 * Problem: Q0.181 - Check Palindrome Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
      int n=num;
      int rev=n%10;
      n=n/10;
      while(n!=0)
        {
          int temp=n%10;
          rev=(rev*10)+temp;
          n=n/10;
        }
      if(num==rev)
        System.out.println("Yes");
      else
        System.out.println("No");
    }
}
