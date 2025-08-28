package lec6_array;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Remove_Duplicate_Elements {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        System.out.println("Enter int (0 to stop)");
        int num;
        do {
            num = sc.nextInt();
            if (num != 0) {
                list1.add(num);

            }
        } while (num != 0);
        System.out.print("Arraylist 1: ");
        for (int i = 0; i < list1.size(); i++) {
            System.out.print(list1.get(i) + " ");

        }
        for (int i = 0; i < list1.size(); i++) {

            if (!list2.contains(list1.get(i))) {
                list2.add(list1.get(i));
            }
        }
        
        System.out.print("\nArray list 2: ");
        for (int i = 0; i < list2.size(); i++) {
            
            System.out.print(list2.get(i)+" ");
        }
 sc.close();
    }
}
