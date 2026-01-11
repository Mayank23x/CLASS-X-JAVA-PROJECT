 import java.util.Scanner;
public class  odd_Even_Sum_Array {
    // 10. Array of even and odd
    public static void main()  {
        Scanner sc=new Scanner(System.in);
        int x=10;
        int odd = 0, even = 0;
        int[] a = new int[x];
        for (int i = 0; i <= x - 1; i++) {
            System.out.print("Enter the number : ");
            a[i] = sc.nextInt();
        }
        for (int i = 0; i <= x - 1; i++) {
            if (a[i] % 2 == 0) {
                even += a[i];
            } else {
                odd += a[i];
            }
        }
        System.out.println("Sum of even number : " + even);
        System.out.println("Sum of odd number : " + odd);
    }
}
