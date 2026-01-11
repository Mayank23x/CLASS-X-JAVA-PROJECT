import java.util.*;
public class IMEI_Number
{
    // 1. IMEI number (International Mobile Equipment Identity)
    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the 14-digit Number: "); 
        String imeiNumber=sc.next();
        // Ensure that the IMEI number is exactly 14 digits long
        if (imeiNumber.length() != 14) {
            System.out.println("Invalid IMEI number. It should be exactly 14 digits long.");
            return;
        }

        int sum = 0;
        int multiplier = 1;

        // Start from the rightmost digit and perform the Luhn algorithm
        for (int i = imeiNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(imeiNumber.charAt(i));
            int doubledDigit = digit * multiplier;

            // Add the individual digits of the doubled number if it is greater than 9
            sum += (doubledDigit % 10) + (doubledDigit / 10);

            // Toggle the multiplier between 1 and 2 for every other digit
            multiplier = (multiplier == 1) ? 2 : 1;
        }

        int checkDigit = (sum * 9) % 10;
        String imeiWithCheckDigit = imeiNumber + checkDigit;
        System.out.println("Last IMEI digit: "+checkDigit);
        System.out.println("IMEI number with check digit: " + imeiWithCheckDigit);
    }
}