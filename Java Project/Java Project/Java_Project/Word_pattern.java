import java.util.*;
public class Word_pattern {
    // 16.Trail pattern
    public static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Word : "); 
        String a=sc.next();
        int w = a.length();
        String rev = "";
        for (int i = w; i > 0; --i) {
            rev = rev + (a.charAt(i - 1));
        }
        for (int i = 0; i <= w - 1; i++) {
            for (int j = i; j >= 0; j--) {
                System.out.print(rev.charAt(j));
            }
            System.out.println();
        }

    }
}
