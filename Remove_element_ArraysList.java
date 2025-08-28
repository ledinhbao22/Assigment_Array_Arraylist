
package lec6_array;

import java.util.Scanner;

import java.util.ArrayList;
public class Remove_element_ArraysList {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(60);
        list.add(25);
        list.add(80);
        list.add(5);
        list.add(95);
        System.out.println("Original array list: "+ list);
        for (int i=list.size()-1;i>=0;i--)
        {
            if (list.get(i)>50)
            {
                list.remove(i);
            }
        }
        System.out.println("List after remove number>50: "+ list);
        
    }
}
