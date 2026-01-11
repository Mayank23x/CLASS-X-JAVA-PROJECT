 import java.util.*;
public class Number_Frequency {
    // 11.No. of time number is repeated
    public static void main()  {
        Scanner sc=new Scanner(System.in);
        int x=10;
        int[] n = new int[x];
        int visited=-1;
        int[] a = new int[x];
        for (int i = 0; i <= x - 1; i++) {
            System.out.print("Enter the number : ");
            a[i] = sc.nextInt();
        }

        for (int i = 0; i <= x - 1; i++) {
            int count=1;
            for (int j =i+1; j <= x-1; j++) {
                if (a[j] == a[i]) {
                    count++;
                    n[j]=visited;
                }
            }
            if(n[i]!=visited)
                n[i]=count;
        }
        for (int i = 0; i <= x - 1; i++) {
            if(n[i]!=visited)
                System.out.println(a[i] + " Frequency :" + n[i]);
        }
    }
}