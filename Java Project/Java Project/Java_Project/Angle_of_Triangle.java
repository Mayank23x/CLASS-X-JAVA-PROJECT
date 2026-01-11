import java.util.*;
public class Angle_of_Triangle {
    //5.Angle of Triangle
    public static void main() 
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the 1st angle of Triangle : "); 
        int x=sc.nextInt();
        System.out.print("Enter the 2nd angle of Triangle : "); 
        int y=sc.nextInt();
        System.out.print("Enter the 3rd angle of Triangle : "); 
        int z=sc.nextInt();
        if ((x + y + z)==180) {
            System.out.println("Triangle is possible");
            if (x == y || y == z ) {
                System.out.println("It is an isosceles triangle ");
            }
            else if (x == y && y == x && z == x) {
                System.out.println("It is an equilateral triangle ");
            } else {
                System.out.println("It is an scalene triangle ");
            }
        } else {
            System.out.println("Triangle not possible ");
        }
    } 
}
