package lec6_array;


public class Reverse_an_Array {

    public static void reverse(int[] ints) {
        int[] in = {11, 42, -5, 27, 0, 89};

        int n = in.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = in[i];
            in[i] = in[n - i - 1];
            in[n - i - 1] = temp;
        }
    }

   public static void main(String[] args) {
        int[] in = {11, 42, -5, 27, 0, 89};
        
        System.out.println("Before reverse:");
        for (int x : in) {
            System.out.print(x + " ");
        }
        
        reverse(in);
        
        System.out.println("\nAfter reverse:");
        for (int x : in) {
            System.out.print(x + " ");
        }
    }
}
