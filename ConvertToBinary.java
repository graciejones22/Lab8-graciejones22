import java.util.Scanner;
/**
 * This class asks converts user input integers in base 10 to their binary equivalent.
 *
 * @author Gracie
 * @version Fall 2026
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        System.out.print("Enter an integer in [0, 2147483647] or done to end: ");
        String num = scnr.nextLine();

        while (!num.equals("done")){
            System.out.println("The equivalent binary number is: " + convert(Integer.parseInt(num)));
            System.out.println("Press Enter to continue");
            scnr.nextLine();
            System.out.print('\f');

            System.out.print("Enter an integer in [0, 2147483647] or done to end: ");
            num = scnr.nextLine();
        }
    }

    public static String convert(int num){
        Stack<String> stack = new Stack();
        if (num == 0){
            return "0";
        }
        
        while (num > 0){
            stack.push("" + num % 2);
            num = num / 2;
        }

        String bin = "";

        while (!stack.isEmpty()){
            bin += stack.pop();
        }

        return bin;
    }
}