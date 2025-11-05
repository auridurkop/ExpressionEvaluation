//
// Project: ExpressionEvaluation
// TODO 1
// Author: Auri Durkop
//

package com.foothill;

public class ExpressionEvaluation {
    /* --- Do not modify below ---*/
    public static void main(String[] args) {
        String expr, postFix;
        int result;

        expr = "2 + ( 4 + 3 * 2 + 1 ) / 3";
        postFix = toPostFix(expr); // 2 4 3 2 * + 1 + 3 / +
        result = evalPostFix(postFix); // 5
        System.out.println("InFix:   "+expr);
        System.out.println("PostFix: "+postFix);
        System.out.println("Result:  "+result);

        expr = "3 * ( 14 + 5 ) / 2";
        postFix = toPostFix(expr);
        result = evalPostFix(postFix);
        System.out.println("InFix:   "+expr);
        System.out.println("PostFix: "+postFix);
        System.out.println("Result:  "+result);

        expr = "2 * 3 / ( 2 - 1 ) + 5 * -3";
        postFix = toPostFix(expr);
        result = evalPostFix(postFix);
        System.out.println("InFix:   "+expr);
        System.out.println("PostFix: "+postFix);
        System.out.println("Result:  "+result);

        expr = "7 - ( 2 * 3 + 5 ) * ( 8 - 4 / 2 )";
        postFix = toPostFix(expr);
        result = evalPostFix(postFix);
        System.out.println("InFix:   "+expr);
        System.out.println("PostFix: "+postFix);
        System.out.println("Result:  "+result);
    }
    /* --- Do not modify above ---*/

    // converts infix expression passed in to postfix
    // returns the postfix expression
    public static String toPostFix(String infixExpr) {
        // TODO 2
        GenericStack<String> stack = new GenericStack<String>();
        String result = "";
        String value = ""; // building a number (can start with '-')
        char prevNonSpace = '\0'; // last non-space we saw

        for (int i = 0; i < infixExpr.length(); i++) {
            char c = infixExpr.charAt(i);

            if (c == ' ') {
                // finish a number if we were building one
                if (!value.isEmpty()) {
                    result = result + value + " ";
                    value = "";
                }
                continue;
            }

            // detect unary minus: '-' that starts a number
            // occurs at start, or right after '(' or another operator
            if (c == '-' &&
                    (value.isEmpty()) && // not already building a number
                    (prevNonSpace == '\0' || prevNonSpace == '(' || prevNonSpace == '+' ||
                            prevNonSpace == '-' || prevNonSpace == '*' || prevNonSpace == '/')) {

                // lookahead: if next char is a digit, treat as negative number start
                if (i + 1 < infixExpr.length() && Character.isDigit(infixExpr.charAt(i + 1))) {
                    value = "-"; // start a negative number token
                    prevNonSpace = c;
                    continue;
                }
                // else fall through and treat as operator
            }

            if (Character.isDigit(c)) {
                value = value + c; // build (possibly negative) multi-digit number
            }
            else if (c == '(') {
                stack.push("(");
            }
            else if (c == ')') {
                // flush number first
                if (!value.isEmpty()) {
                    result = result + value + " ";
                    value = "";
                }
                // pop until '('
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    result = result + stack.pop() + " ";
                }
                if (!stack.isEmpty()) stack.pop(); // remove '('
            }
            else if (c == '+' || c == '-' || c == '*' || c == '/') {
                // flush number first
                if (!value.isEmpty()) {
                    result = result + value + " ";
                    value = "";
                }
                // pop operators with >= precedence
                while (!stack.isEmpty() && !stack.peek().equals("(") &&
                        getPrec(stack.peek()) >= getPrec(Character.toString(c))) {
                    result = result + stack.pop() + " ";
                }
                stack.push(Character.toString(c));
            }

            prevNonSpace = c;
        }

        // trailing number
        if (!value.isEmpty()) {
            result = result + value + " ";
        }

        // remaining operators
        while (!stack.isEmpty()) {
            result = result + stack.pop() + " ";
        }

        return result;
    }


    // converts postfix expression passed in
    // returns the resulting value
    public static int evalPostFix(String postfixExpr) {
        // TODO 3
        GenericStack<Integer> stack = new GenericStack<Integer>();
        String value = "";

        for (int i = 0; i < postfixExpr.length(); i++) {
            char c = postfixExpr.charAt(i);

            if (c == ' ') {
                if (!value.isEmpty()) {
                    stack.push(Integer.parseInt(value));
                    value = "";
                }
                continue;
            }

            // Handle start of a negative number in postfix: '-' followed by a digit
            if (c == '-' && value.isEmpty()
                    && (i + 1 < postfixExpr.length())
                    && Character.isDigit(postfixExpr.charAt(i + 1))) {
                value = "-";    // begin building a negative number
                continue;
            }

            if (Character.isDigit(c)) {
                value = value + c; // build (possibly negative) multi-digit number
            }
            else if (c == '+' || c == '-' || c == '*' || c == '/') {
                if (stack.getSize() < 2) {
                    throw new IllegalStateException("Not enough numbers before operator " + c);
                }
                int b = stack.pop();
                int a = stack.pop();
                int r;

                if (c == '+') r = a + b;
                else if (c == '-') r = a - b;
                else if (c == '*') r = a * b;
                else { // '/'
                    if (b == 0) throw new ArithmeticException("Division by zero");
                    r = a / b;
                }

                stack.push(r);
            }
            // else ignore any other chars
        }

        if (!value.isEmpty()) {
            stack.push(Integer.parseInt(value));
        }

        if (stack.getSize() != 1) {
            throw new IllegalStateException("Postfix expression is invalid: stack has " + stack.getSize());
        }
        return stack.pop();
    }

    // TODO 4
    public static int getPrec(String op) {
        if (op.equals("*") || op.equals("/")) return 2;
        if (op.equals("+") || op.equals("-")) return 1;
        return 0;
    }

}

// TODO 5
/*
InFix:   2 + ( 4 + 3 * 2 + 1 ) / 3
PostFix: 2 4 3 2 * + 1 + 3 / +
Result:  5
InFix:   3 * ( 14 + 5 ) / 2
PostFix: 3 14 5 + * 2 /
Result:  28
InFix:   2 * 3 / ( 2 - 1 ) + 5 * -3
PostFix: 2 3 * 2 1 - / 5 -3 * +
Result:  -9
InFix:   7 - ( 2 * 3 + 5 ) * ( 8 - 4 / 2 )
PostFix: 7 2 3 * 5 + 8 4 2 / - * -
Result:  -59
*/
