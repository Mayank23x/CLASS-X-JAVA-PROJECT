import java.util.*;
public class Number_Pattern
{
    // 3.Pattern
    public static void main() 
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the single-digit size : "); 
        int x=sc.nextInt();
        if(x<10){
            for (int i = 1; i <= x; i++) 
            {
                for (int j = x; j > i; j--) 
                {
                    System.out.print("1 ");
                }
                for (int j = 1; j <= i; j++) 
                {
                    System.out.print(i + " ");
                }
                System.out.println();
            }
        }
        else
        {
            System.out.println("Invalid size");
        }
    }
}
