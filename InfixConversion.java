import java.util.Stack;

public class InfixConversion {

    // Function to check precedence
    static int precedence(char ch) {
        switch (ch) {
            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
                return 2;

            case '^':
                return 3;
        }
        return -1;
    }

    // Check if character is operand
    static boolean isOperand(char ch) {
        return Character.isLetterOrDigit(ch);
    }

    // Infix to Postfix
    static String infixToPostfix(String exp) {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            // If operand, add to output
            if (isOperand(ch)) {
                result.append(ch);
            }

            // If '(', push to stack
            else if (ch == '(') {
                stack.push(ch);
            }

            // If ')', pop until '('
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop());
                }
                stack.pop(); // remove '('
            }

            // If operator
            else {
                while (!stack.isEmpty() &&
                       precedence(ch) <= precedence(stack.peek())) {
                    result.append(stack.pop());
                }
                stack.push(ch);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }

    // Reverse string
    static String reverse(String exp) {
        return new StringBuilder(exp).reverse().toString();
    }

    // Infix to Prefix
    static String infixToPrefix(String exp) {
        // Step 1: Reverse
        String reversed = reverse(exp);

        // Step 2: Replace brackets
        StringBuilder modified = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char ch = reversed.charAt(i);

            if (ch == '(')
                modified.append(')');
            else if (ch == ')')
                modified.append('(');
            else
                modified.append(ch);
        }

        // Step 3: Convert to postfix
        String postfix = infixToPostfix(modified.toString());

        // Step 4: Reverse postfix → prefix
        return reverse(postfix);
    }

    public static void main(String[] args) {
        String infix = "(A+B)*(C-D)";

        String postfix = infixToPostfix(infix);
        String prefix = infixToPrefix(infix);

        System.out.println("Infix:   " + infix);
        System.out.println("Postfix: " + postfix);
        System.out.println("Prefix:  " + prefix);
    }
}