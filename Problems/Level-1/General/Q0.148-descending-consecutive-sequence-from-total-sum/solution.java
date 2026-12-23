/**
 * Problem: Q0.148 - Descending Consecutive Sequence from Total Sum
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-23
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum=0;
      int n=sc.nextInt();
      int a[]=new int[n];
      for(int i=0;i<n;i++)
        {
          a[i]=sc.nextInt();
          sum=sum+a[i];
        }
      for(int i=0;i<n;i++)
        {
          a[i]=sum-a[i];
          System.out.print(a[i]+" ");
        }
    }
}
