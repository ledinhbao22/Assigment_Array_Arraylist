
package lec6_array;

import java.util.Scanner;
import java.util.Arrays;
  
public class Swap_2_element {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int[] arr=new int[3];
        System.out.println("Enter value: ");
        for (int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
    }
        System.out.print("original array: "+ Arrays.toString(arr));
        swap(arr,1,2);
        System.out.println("\nArray after swap: "+ Arrays.toString(arr));

    }
    public static void swap(int[]arr,int index1,int index2) {
        int temp=arr[index1]; 
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }
}
