package lec6_array;

import java.util.Scanner;

public class Find_the_Maximum_and_Minimum_Value {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of integer: ");
        int n = sc.nextInt();
        int in[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter an int: ");
            in[i] = sc.nextInt();

        }
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (in[i] > max) {
                max = in[i];
            }
        }
        int min=in[0];
        for (int i=1;i<n;i++)
        {
            if(in[i]<min){
            min=in[i];
        }
    }
        System.out.println("Max value is "+ max);
        System.out.println("Min value is "+min);
}
}
