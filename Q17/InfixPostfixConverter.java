import java.util.*;

public class InfixPostfixConverter {
    static int precedence(String op) {
        if (op.equals("*") || op.equals("/")) return 2;
        if (op.equals("+") || op.equals("-")) return 1;
        return 0;
    }

    static boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/");
    }

    public static String convert(String infix) {
        Stack<String> stack = new Stack<>();
        String postfix = "";
        String[] tokens = infix.replace("–", "-").trim().split("\\s+");

        for (String t : tokens) {
            if (t.equals("(")) {
                stack.push(t);
            } else if (t.equals(")")) {
                while (!stack.peek().equals("("))
                    postfix += stack.pop() + " ";
                stack.pop();                       // discard "("
            } else if (isOperator(t)) {
                while (!stack.isEmpty() &&
                       precedence(stack.peek()) >= precedence(t))
                    postfix += stack.pop() + " ";
                stack.push(t);
            } else {
                postfix += t + " ";                // operand
            }
        }
        while (!stack.isEmpty())
            postfix += stack.pop() + " ";
        return postfix.trim();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine();
        if (line.trim().isEmpty()) continue;
            System.out.println(convert(line));
        }
    }
}
