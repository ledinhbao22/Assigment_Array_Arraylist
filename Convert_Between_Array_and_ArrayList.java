
package lec6_array;

import java.util.Scanner;
import java.util.ArrayList;
public class Convert_Between_Array_and_ArrayList {
    public static ArrayList<String> arrayToArrayList(String[] arr) {
        ArrayList<String> list = new ArrayList<>();
        for (String s : arr) {  
            list.add(s);
        }
        return list; 
    }

    public static String[] arrayListToArray(ArrayList<String> list) {
        String[] arr = new String[list.size()];
        arr = list.toArray(arr);  
        return arr; 
    }

    public static void main(String[] args) {
       
        String[] arr = {"Ann", "Bob"};
        ArrayList<String> list = arrayToArrayList(arr);
        System.out.println("ArrayList: " + list);

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Charles");
        list2.add("David");
        String[] arr2 = arrayListToArray(list2);
        System.out.print("Array: ");
        for (String s : arr2) {
            System.out.print(s + " ");
        }
    }
}