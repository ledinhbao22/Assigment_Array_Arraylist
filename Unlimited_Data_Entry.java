package lec6_array;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Unlimited_Data_Entry {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        int sum = 0;
        int num = 0;
        System.out.println("Enter integer(enter -1 to stop and caculate sum): ");
        do {
            num = sc.nextInt();
            if (num != -1) {
                list.add(num);
                sum+=num;
            }
        } while (num != -1);
        System.out.println("Number you entered: " );
        for (int i=0;i<list.size();i++)
        {
             System.out.print(list.get(i)+" ");
        }
        System.out.println("");
        System.out.println("sum is: "+sum);
    }
}
