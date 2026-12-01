import java.util.*;

public class BalanceHTML {
    public static String check(String html) {
        Stack<String> stack = new Stack<>();
        int i = 0;
        while ((i = html.indexOf('<', i)) != -1) {
            int end = html.indexOf('>', i);
            if (end == -1)
                return "Not balance";
            String tag = html.substring(i + 1, end).replace(" ", "").toLowerCase();
            i = end + 1;

            if (tag.startsWith("/")) {                 // closing tag, e.g. /p
                String name = tag.substring(1);
                if (stack.isEmpty() || !stack.pop().equals(name))
                    return "Not balance";
            } else {                                   // opening tag, e.g. p
                stack.push(tag);
            }
        }
        if (stack.isEmpty())
            return "Balance";
        else
            return "Not balance";
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String html = in.nextLine();
        System.out.println(check(html));
    }
}
