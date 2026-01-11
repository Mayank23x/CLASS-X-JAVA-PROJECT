 import java.util.*;
public class Same_letter {
    // 18.Begin and end with same alphabet
    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the sentence : "); 
        String s=sc.nextLine();     
        String w="";
        char fc,lc;
        int i;
        for(i=0; i<s.length(); i++)
        {
            if(s.charAt(i)!=' ')
            {
                //concatenates the character until we find a space
                w=w+s.charAt(i);
            }
            else
            {
                // first character
                fc=Character.toLowerCase(w.charAt(0));

                // last character
                lc=Character.toLowerCase(w.charAt(w.length()-1));

                if(fc==lc)
                {
                    System.out.print(w+" ");
                }
                w="";
            }
        }
        System.out.println(" ");
    }
}