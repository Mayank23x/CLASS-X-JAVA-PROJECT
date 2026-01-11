import java.util.Scanner;
public class Digit_Array {
    // 13.single-digit positive numbers
    public static void main()  {
        Scanner sc=new Scanner(System.in);
        int x=10;
        int[] a = new int[x];

        for (int i = 0; i <= x - 1; i++) {
            System.out.print("Enter the number : ");
            a[i] = sc.nextInt();
        }
        int n=0;
        System.out.println("Single-digit number not persent : ");
        for(int i=0;i<=x-1;i++){
            for (int j = 0; j <= x-1; j++) {
                if(a[j]==i)
                {
                    n=i; 
                }
            }
            if(n==i)
            {
                n=0;
            }
            else
            {
                System.out.print(i+" ");
            }
        }
        System.out.println(" ");
    }
}
