import java.util.Scanner;
/**
 * Write a description of class ConvertToBinary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        String num;

        do {
            System.out.println("Enter an integer in [0, 2147483647] or done to end: ");
            num = scnr.next();
            if (!num.equals("done")){
                System.out.println("The equivalent binary number is: " + convert(Integer.parseInt(num)));
                System.out.println("Press Enter to continue");
            }
        } while (!num.equals("done"));
    }

    public static String convert(int num){
        Stack<String> stack = new Stack();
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