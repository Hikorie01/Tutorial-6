import java.util.*;

public class BalanceSymbol {
    public static String check(String line) {
        if (!line.trim().endsWith(";"))
            return "ERROR: no END OF STRING in the expression";

        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty())
                    return "Unbalance";
                char top = stack.pop();
                if ((ch == ')' && top != '(') || (ch == ']' && top != '['))
                    return "Unbalance";
            }
        }
        if (stack.isEmpty())
            return "Balance";
        else
            return "Unbalance";
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine();
        if (line.trim().isEmpty()) continue;
            System.out.println(check(line));
        }
    }
}
