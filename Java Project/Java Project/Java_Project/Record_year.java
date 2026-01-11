import java.util.Scanner;
public class Record_year {
    // 14.year of graduation from school Record
    public static void main() {
        int[] a = {1982,1987, 1993 ,1996, 1999, 2003, 2006, 2007, 2009, 2010};
        Scanner me = new Scanner(System.in);
        System.out.print("Enter the year (Find): ");
        int year = me.nextInt();
        int l=0,h = a.length-1,idx=-1;
        while(l<=h){
            int m=(l+h)/2;
            if(a[m]==year){
                idx=m;
                break;
            }
            else if(a[m]<year)
            {
                l=m+1;
            }
            else
            {
                h=m-1;
            }
        }
        if(idx == -1)
        {
            System.out.println("Record does not exist : " +year);
        } else {
            System.out.println("Record exist : " + year);
        }
    }
}
