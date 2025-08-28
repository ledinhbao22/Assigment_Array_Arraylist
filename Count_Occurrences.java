
package lec6_array;

import java.util.Scanner;
public class Count_Occurrences {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter number of integer: ");
        int n = sc.nextInt();
        int in[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter an int: ");
            in[i] = sc.nextInt();

        }
        System.out.println("Enter an number you want to find: ");
        int x=sc.nextInt();
        int count=0;
        for (int i=0;i<n;i++)
        {
            if(in[i]==x)
            {
            count++;
            }
            
        }
        System.out.println("number you want to find appear "+ count +" times");
    }
}
