package KrishnaSIR;
import java.util.Stack;

public class InfixToPostfix
{
    static int getPrecedence(char ch)
    {
        switch (ch)
        {
            case '+':
            case '-': return 1;
            case '*':
            case '/':
            case '%': return 2; // % treated with same precedence as * and /
        }
        return -1;
    }

    public static String convertToPostfix(String infix)
    {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();


        // Step 1: Add ')' to end of expression
        String expression = infix + ")";
        // Step 2: Push '(' to stack
        stack.push('(');


        // Step 3: Scan expression
        for (int i = 0; i < expression.length(); i++)
        {
            char c = expression.charAt(i);
            if (Character.isLetterOrDigit(c))
            {
                result.append(c).append(" "); // Adding spaces for clarity like your image
            }
            else if (c == '(') {
                stack.push(c);
            }
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop()).append(" ");
                }
                stack.pop(); // Discard '('
            }
            else if (isOperator(c)) {
                // Pop operators with higher or equal precedence
                while (!stack.isEmpty() && getPrecedence(stack.peek()) >= getPrecedence(c)) {
                    result.append(stack.pop()).append(" ");
                }
                stack.push(c);
            }
        }
        return result.toString().trim();
    }
    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%';
    }
    public static void main(String[] args) {
        String input = "A-(B/C+(D%E*F)/G)*H";
        System.out.println("Output: " + convertToPostfix(input));
    }
}