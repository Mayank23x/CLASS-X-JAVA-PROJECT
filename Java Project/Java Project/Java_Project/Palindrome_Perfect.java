import java.util.*;
public class Palindrome_Perfect {
    // 7.Menu drive
    public static void main() 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("=========MENU=========");
        System.out.println("1.PALINDROME NUMBER");
        System.out.println("2.PRIME NUMBER");
        System.out.println("3.EXIT");
        System.out.print("Enter the choice : "); 
        int n=sc.nextInt();
        int x;
        switch (n) 
        {
                // palindrome
            case 1:
                System.out.print("Enter the number :");
                x=sc.nextInt();
                int re = 0, rm, ro;// reverse,reminder,orignal vaue
                ro = x;
                while (ro != 0) 
                {
                    re = (re * 10) + (ro % 10);
                    ro /= 10;// shorthand way or write ro=r/10
                }
                if (re == x) 
                {
                    System.out.println("It is palindrome number "+x);
                } 
                else 
                {
                    System.out.println(" It is not-palindrome number "+x);
                }
                break;
                // Perfect Number
            case 2:
                System.out.print("Enter the number :");
                x=sc.nextInt();
                int add = 0;
                for (int i = 1; i <= x / 2; i++) 
                {
                    if (x % i == 0) 
                    {
                        add = add + i;
                    }
                }
                if (add == x) 
                {
                    System.out.println(x + " It is a perfect number ");
                } 
                else 
                {
                    System.out.println(x + " It is not a perfect number ");
                }
                break;
            default:
                System.out.println("Invalid choice ");
        }
    }
}
