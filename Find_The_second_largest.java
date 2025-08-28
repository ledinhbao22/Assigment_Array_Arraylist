package lec6_array;

import java.util.Scanner;
import java.util.Arrays;

public class Find_The_second_largest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();

        }
        System.out.println("Array: " + Arrays.toString(arr));
             int max = Integer.MIN_VALUE;
            int second = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            
                if (arr[i]>max)
                {
                   second=max;
                   max=arr[i];
                } else if(arr[i]<max&&arr[i]>second)
                {
                    second=arr[i];
            }
        }      
                
        System.out.println("The second large is : "+ second);
    

}
}