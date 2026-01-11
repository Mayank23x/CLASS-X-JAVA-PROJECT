import java.util.Scanner;

public class Odd_Even_Seperation {
    // 12.Array of even and odd in seperate blocks
    public static void main()  {
        Scanner sc=new Scanner(System.in);
        int x=10;
        int[] a = new int[x];
        int evenSize = 0;
        int oddSize = 0;
        for (int i = 0; i <= x - 1; i++) {
            System.out.print("Enter the number : ");
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < x; i++) {
            if (a[i] % 2 == 0)
                evenSize++;
            else
                oddSize++;
        }
        // odd and even as with size
        int[] even = new int[evenSize];
        int[] odd = new int[oddSize];
        // odd and even a iterator
        int j = 0, k = 0;
        for (int i = 0; i < x; i++) {
            if (a[i] % 2 == 0)
                even[j++] = a[i];
            else
                odd[k++] = a[i];
        }
        // print array method
          System.out.print("Original Array contains: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.print("Even Array contains: ");
        for (int i = 0; i < even.length; i++) {
            System.out.print(even[i] + " ");
        }
        System.out.println();
        System.out.print("Odd Array contains: ");
        for (int i = 0; i < odd.length; i++) {
            System.out.print(odd[i] + " ");
        }
        System.out.println(" ");
    }
}
