package lec6_array;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class To_Do_List_Management {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> list = new ArrayList<>();
        System.out.println("------menu------");
            System.out.println("1.add task");
            System.out.println("2.view task");
            System.out.println("3. remove task");
            System.out.println("4. exit");
            System.out.println("Nhap lua chon: ");
        while (true) {
            int choice=sc.nextInt();
                        sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter a new task: ");
                    String task = sc.nextLine();
                    list.add(task);
                    break;
                case 2:
                    System.out.println("Your task to day: ");
                    for (int i = 0; i < list.size(); i++) {
                        System.out.println("+ " + list.get(i));
                    }
                    break;
                case 3:
                    System.out.println("Enter index task you want to remove: ");
                    int index = sc.nextInt();

                    if (index >= 0 && index < list.size()) {
                        list.remove(index);

                        System.out.println("removed!");
                    } else {
                        System.out.println("wrong index!");
                    }
                    break;
                case 4:
                    return; 
                   
                default:
                    System.out.println("Invalid choice");
                   

            }
        }
    }
}
