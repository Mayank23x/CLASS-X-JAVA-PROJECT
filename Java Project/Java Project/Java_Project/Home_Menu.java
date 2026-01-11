import java.util.*;
public class Home_Menu                                                                       
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("===========MENU============");
        System.out.println("1.IMEI NUMBER");
        System.out.println("2.TRIBONACCI SERIES");
        System.out.println("3.NUMBER PATTERN");
        System.out.println("4.ANGLE OF TRIANGLE");
        System.out.println("5.SIDE OF TRIANGLE");
        System.out.println("6.PELL SERIES");
        System.out.println("7.PALINDROME-PERFECT NUMBER");
        System.out.println("8.REMOVE ODD DIGIT");
        System.out.println("9.EVIL NUMBER");
        System.out.println("10.ODD-EVEN SUM ARRAY");
        System.out.println("11.NUMBER FREQUENCY ARRAY");
        System.out.println("12.ODD-EVEN SEPERATION");
        System.out.println("13.DIGIT-NOT PRESENT ARRAY");
        System.out.println("14.RECORD YEAR");
        System.out.println("15.VOWELS COUNT");
        System.out.println("16.WORD-PATTERN");
        System.out.println("17.SURNAME");
        System.out.println("18.SAME LETTERS");
        System.out.println("19.LONGEST WORD");
        System.out.println("20.CONSECUTIVE LETTERS");
         while(true){
        System.out.print("Enter the choice :");
        int ch=sc.nextInt();
            switch(ch){
                case 1:
                    System.out.println("******1.IMEI NUMBER******");
                    IMEI_Number.main();
                    break;
                case 2:
                    System.out.println("******2.TRIBONACCI SERIES******");
                    Tribonacci_Series.main();
                    break;
                case 3:
                    System.out.println("******3.NUMBER PATTERN******");
                    Number_Pattern.main();
                    break;
                case 4:
                    System.out.println("******4.ANGLE OF TRIANGLE******");
                    Angle_of_Triangle.main();
                    break;
                case 5:
                    System.out.println("******5.SIDE OF TRIANGLE******");
                    Side_of_Triangle.input();
                    Side_of_Triangle.main();
                    break;
                case 6:
                    System.out.println("******6.PELL SERIES******");
                    Pell_series.main();
                    break;
                case 7:
                    System.out.println("******7.PALINDROME-PERFECT NUMBER******");
                    Palindrome_Perfect.main();
                    break;
                case 8:
                    System.out.println("******8.REMOVE ODD DIGIT******");
                    Remove_odd_digit.main();
                    break;
                case 9:
                    System.out.println("******9.EVIL NUMBER******");
                    Evil_Number.main();
                    break;
                case 10:
                    System.out.println("******10.ODD-EVEN SUM ARRAY******");
                    odd_Even_Sum_Array.main();
                    break;
                case 11:
                    System.out.println("******11.NUMBER FREQUENCY ARRAY******");
                    Number_Frequency.main();
                    break;
                case 12:
                    System.out.println("******12.ODD-EVEN SEPERATION*******");
                    Odd_Even_Seperation.main();
                    break;
                case 13:
                    System.out.println("******13.DIGIT-NOT PRESENT ARRAY******");
                    Digit_Array.main();
                    break;
                case 14:
                    System.out.println("******14.RECORD YEAR******");
                    Record_year.main();
                    break;
                case 15:
                    System.out.println("******15.VOWELS COUNT******");
                    Vowels_Count.main();
                    break;
                case 16:
                    System.out.println("******16.WORD-PATTERN******");
                    Word_pattern.main();
                    break;
                case 17:
                    System.out.println("******17.SURNAME******");
                    Surname.input();
                    Surname.main();
                    break;
                case 18:
                    System.out.println("******18.SAME LETTERS******");
                    Same_letter.main();
                    break;
                case 19:
                    System.out.println("******19.LONGEST WORD******");
                    Longword.main();
                    break;
                case 20:
                    System.out.println("******20.CONSECUTIVE PAIR******");
                    Consecutive_pair.main();
                    break;
                default:
                    System.out.println("Invalid choice");
                    System.out.println("ENTER 1 FOR CONTINUE AND 0 FOR EXIT ");
                    int cho=sc.nextInt();
                    if(cho==1)
                    {
                        System.out.println("Continue the program ! ");
                        Home_Menu.main();
                    }
                    else
                    {
                        Exit.main();
                        System.exit(0);
                    }
            }
        }
    }
}