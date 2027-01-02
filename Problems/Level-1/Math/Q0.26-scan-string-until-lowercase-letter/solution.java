/**
 * Problem: Q0.26 - Scan String Until Lowercase Letter
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
      for(int i=0;i<s.length();i++)
        {
          if(s.charAt(i)>='a'&&s.charAt(i)<='z')
            break;
          else
            System.out.print(s.charAt(i));
        }
    }
}
