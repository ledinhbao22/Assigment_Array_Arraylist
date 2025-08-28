package lec6_array;

import java.util.Scanner;
import java.util.Arrays;

public class Concatenate_Two_Arrays {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr1 = new int[3];
        int[] arr2 = new int[3];
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();

        }
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();

        }
        System.out.print("Array 1: " + Arrays.toString(arr1));
        System.out.print("\nArray 2:" + Arrays.toString(arr2));
        int[] arr3 = new int[arr1.length + arr2.length];
       for (int i=0;i<arr1.length;i++)
       {
           arr3[i]+=arr1[i];
       }
       for (int i=0;i<arr2.length;i++)
       {
           arr3[arr1.length+i]+=arr2[i];
       
       }
       
       
        System.out.println("\nnew array after connect: " + Arrays.toString(arr3));
    }
}
