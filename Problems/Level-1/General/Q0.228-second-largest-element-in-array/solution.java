/**
 * Problem: Q0.228 - Second Largest Element in Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-01
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int n=sc.nextInt();
      int a[]=new int[n];
      for(int i=0;i<n;i++)
        a[i]=sc.nextInt();
      int m1=0,m2=0;
      if(a[0]>a[1])
      {
        m1=a[0];
        m2=a[1];
      }
      else
      {
        m1=a[1];
        m2=a[0];
      }
      for(int i=0;i<n;i++)
        {
          if(a[i]>m1)
          {
            m2=m1;
            m1=a[i];
          }
          else if(a[i]>m2&&a[i]!=m1)
            m2=a[i];
        }
      System.out.println(m2);
    }
}
