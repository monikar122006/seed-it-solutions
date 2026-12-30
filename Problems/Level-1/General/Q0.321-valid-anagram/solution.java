/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.next();
      String t=sc.next();
      int count=0;
      if(s.length()!=t.length())
        System.out.println("false");
      else
      {
        int[] a=new int[256];
        for(int i=0;i<s.length();i++)
          {
            a[s.charAt(i)]++;
            a[t.charAt(i)]--;
          }
            for(int j=0;j<256;j++)
              {
                if(a[j]!=0)
                {
                  count=1;
                  break;
                }
              }
          System.out.println(count==0?"true":"false");
      }
    }
}
