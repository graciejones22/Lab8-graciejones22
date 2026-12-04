import java.util.Scanner;
/**
 * This class calculates the result of user input postfix expressions using a stack.
 *
 * @author Gracie
 * @version Fall 2026
 */
public class PostFixCalculator
{
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        System.out.print("Enter a postfix expression or DONE to end: ");
        String expr = scnr.nextLine();

        while (!expr.equalsIgnoreCase("DONE")){
            System.out.println("The expression " + expr + " evaluates to " + evaluate(expr));
            System.out.println("Press Enter to continue");
            scnr.nextLine();
            System.out.print('\f');

            System.out.print("Enter a postfix expression or DONE to end: ");
            expr = scnr.nextLine();
        }
    }
    
    public static double evaluate(String postfix){
        Stack<Double> stack = new Stack();
        String[] expr = postfix.split(" ");
        
        for (int i = 0; i < expr.length; i++){
            if (expr[i].equals("+")){
                double x = stack.pop();
                double y = stack.pop();
                stack.push(x + y);
            } else if (expr[i].equals("-")){
                double x = stack.pop();
                double y = stack.pop();
                stack.push(y - x);
            } else if (expr[i].equals("*")){
                double x = stack.pop();
                double y = stack.pop();
                stack.push(x * y);
            } else if (expr[i].equals("/")){
                double x = stack.pop();
                double y = stack.pop();
                stack.push(y / x);
            } else {
                stack.push(Double.parseDouble(expr[i]));
            }
        }
        
        return stack.pop();
    }
}