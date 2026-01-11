import java.util.*;
public class Pell_series
{
    // 6.Pell series
    public static void main() 
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size : "); 
        int x=sc.nextInt();
        int a = 1, b = 2, sum = 0;
        System.out.print(a + " " + b);
        for (int i = 1; i <= x; i++) 
        {
            a = (a + b);
            sum = a + b;
            System.out.print(" " + sum);
            a = b;
            b = sum;
        }
        System.out.println(" ");
    }
}