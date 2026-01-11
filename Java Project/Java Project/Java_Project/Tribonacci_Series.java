import java.util.*;
public class Tribonacci_Series
{
    // 2.Tribonacci Number
    public static void main() 
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size : "); 
        int x=sc.nextInt();
        int a = 0, b = 0, c = 1, sum = 0;
        System.out.print(a + ", " + b + ", " + c);
        for (int i = 2; i <= x; i++) 
        {
            sum = a + b + c;
            System.out.print(", " + sum);
            a = b;
            b = c;
            c = sum;
        }
        System.out.println(" ");
    }
}
