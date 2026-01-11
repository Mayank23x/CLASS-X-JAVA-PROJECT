import java.util.*;
public class Evil_Number {
    // 9. Evil number
    public static void main() 
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Number : "); 
        int x=sc.nextInt();
        int n = 0;
        int ro = x;
        while (x != 0) 
        {

            if (x % 2 == 1) 
            {
                n++;
            }
            x /= 2;
        }
        if (n % 2 == 0) 
        {
            System.out.println("Evil Number " + ro);
        } 
        else 
        {
            System.out.println("Evil Number " + ro);
        }
    }
}
