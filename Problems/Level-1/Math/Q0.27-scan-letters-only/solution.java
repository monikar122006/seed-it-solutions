/**
 * Problem: Q0.27 - Scan Letters Only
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
        String word=sc.next();
       for(int i=0;i<word.length();i++)
         {
           if((word.charAt(i)>='A'&&word.charAt(i)<='Z')||(word.charAt(i)>='a'&&word.charAt(i)<='z'))
             System.out.print(word.charAt(i));
           else
             i++;
        }
    }
}
