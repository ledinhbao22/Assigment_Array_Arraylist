package lec6_array;

import java.util.Scanner;
import java.util.Arrays;

public class Character_frequen_array {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter : ");
        String str = sc.nextLine();
        int[] fre = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'a' && c <= 'z') {
                fre[c - 'a']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (fre[i] > 0) {
                System.out.println((char) (i + 'a') + ": " + fre[i]);
            }
        }
    }
}


