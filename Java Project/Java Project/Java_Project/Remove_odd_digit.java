import java.util.*;
public class Remove_odd_digit {
    // 8. removing all odd digits
    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Number : "); 
        int x=sc.nextInt();
        int rm = 0, re = 0, ro;
        int s = 0;
        ro = x;
        while (ro != 0) {
            re = (re * 10) + (ro % 10);
            ro = ro / 10;
        }

        while (re != 0) {
            rm = re % 10;
            if (rm % 2 == 0) {
                s = s * 10 + rm;
            }
            re = re / 10;
        }
        System.out.println(s);
    }
}
