/**
 * Problem: Q0.46 - Classify Character Type
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c=sc.next().charAt(0);
      if((c>='a'&&c<='z')||(c>='A'&&c<='Z'))
        System.out.println("ALPHABET");
      else if(c>='0'&&c<='9')
        System.out.println("NUMBER");
      else
        System.out.println("SPECIAL CHARACTER");
        
    }
}
