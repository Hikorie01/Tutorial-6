import java.util.*;

public class PostfixMachine {
    public static String evaluate(String exp) {
        if (!exp.trim().endsWith(";"))
            return "ERROR: no END OF STRING in the expression";

        Stack<Integer> stack = new Stack<>();
        Scanner input = new Scanner(exp);
        while (input.hasNext()) {
            if (input.hasNextInt()) {
                stack.push(input.nextInt());           // operand
            } else {
                String token = input.next();
                if (token.equals(";"))
                    break;                             // end of expression
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                if (token.equals("+"))
                    stack.push(operand1 + operand2);
                else if (token.equals("-"))
                    stack.push(operand1 - operand2);
                else if (token.equals("*"))
                    stack.push(operand1 * operand2);
                else
                    stack.push(operand1 / operand2);
            }
        }
        return String.valueOf(stack.pop());
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine();
        if (line.trim().isEmpty()) continue;
            System.out.println(evaluate(line));
        }
    }
}
