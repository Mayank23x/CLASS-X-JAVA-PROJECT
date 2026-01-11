  import java.util.*;
public class Vowels_Count {
    // 15.vowels Counts
    public static void main() 

    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Sentence : "); 
        String s=sc.nextLine();
        int l, v = 0;
        char c;
        l = s.length();
        for (int i = 0; i < l; i++)

        {
            c = s.charAt(i);
            if (c == 'A' || c == 'E' || c == 'I' || c == '0' || c == 'U' || c == 'a' || c == 'e' || c == 'i' || c == 'o'
            || c == 'u')

            {
                v++;
            }
        }
        System.out.println("Words : "+s);
        System.out.println("Number of vowels are :" + v);
    }
}
