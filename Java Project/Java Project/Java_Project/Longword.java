import java.util.*;
public class Longword {
    // 19.length of longest word in a Sentence
    public static void main()  {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the sentence : "); 
        String str=sc.nextLine();
        str += " ";
        String word = "", lWord = "";

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {

                if (word.length() > lWord.length())
                    lWord = word;

                word = "";
            }
            else {
                word += str.charAt(i);
            }
        }
        System.out.println("The longest word: " + lWord);
        System.out.println("Number of characters: " + lWord.length());
    }
}
