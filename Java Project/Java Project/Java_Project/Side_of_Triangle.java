 import java.util.*;
public class Side_of_Triangle {
    // 5. Side of a triangle
    static int x,y,z;
    public static void input(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the 1st side of triangle : "); 
        x=sc.nextInt();
        System.out.print("Enter the 2nd side of triangle : "); 
        y=sc.nextInt();
        System.out.print("Enter the 3rd side of triangle : "); 
        z=sc.nextInt();
    }

    public static void main() {
        if ((x+y)>z&&(y+z)>x&&(z+x)>y) 
        {
            System.out.println("Triangle is possible");
            if((x*x+y*y)<(z*z)&&(y*y+z*z)<(x*x)&&(z*z+x*x)<(y*y)) 
            {
                System.out.println("It is an obtuse triangle ");
            }
            else if ((x*x+y*y)==(z*z)||(y*y+z*z)==(x*x)||(z*z+x*x)==(y*y)) 
            {
                System.out.println("It is right-angled triangle ");
            }
            else 
            {
                System.out.println("It is an acute triangle ");
            }
        }
        else 
        {
            System.out.println("Triangle not possible ");
        }
    }
}
