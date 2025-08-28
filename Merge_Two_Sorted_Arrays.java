package lec6_array;

import java.util.Scanner;
import java.util.Arrays;

public class Merge_Two_Sorted_Arrays {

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
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int[] arr3 = new int[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            arr3[i] += arr1[i];
        }
        for (int i=0;i<arr2.length;i++ )
        {
             arr3[arr1.length+i]+=arr2[i];
        }
        System.out.println("After sort and merge: "+ Arrays.toString(arr3));
    }
}
