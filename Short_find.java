package lec6_array;

import java.util.Scanner;
import java.util.Arrays;

public class Short_find {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numbers[] = new int[5];
        System.out.println("Enter 5 integers: ");
        for (int i = 0; i < numbers.length; i++) {
               numbers[i]=sc.nextInt();
        }
        Arrays.sort(numbers);
        System.out.print("Array after sort: " +Arrays.toString(numbers));
        
        System.out.println("\nEnter number you want to find: ");
        int num=sc.nextInt();
        int index=-1;
        for (int i=0;i<numbers.length;i++)
        {
            if (numbers[i]==num)
            {
                index=i;
                break;
            }
        }
        System.out.println("number find at index:  "+ index);
        
    }
}