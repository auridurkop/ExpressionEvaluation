//
// Project: ExpressionEvaluation
// TODO 1
// Author: Auri Durkop
// Purpose: handles infix to postfix conversion and evaluates postfix expressions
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
        String temp = "";
        char prev = ' ';

        for (int i = 0; i < infixExpr.length(); i++) {
            char c = infixExpr.charAt(i);


            // If it's a space, finish the current number and skip
            if (c == ' ') {
                if (!temp.isEmpty()) {
                    result = result + temp + " ";
                    temp = "";
                }
                continue;
            }

            // if number is negative
            if (c == '-' &&
                    (temp.isEmpty()) &&
                    (prev == ' ' || prev == '(' || prev == '+' ||
                            prev == '-' || prev == '*' || prev == '/')) {

                if (i + 1 < infixExpr.length() && Character.isDigit(infixExpr.charAt(i + 1))) {
                    temp = "-";
                    prev = c;
                    continue;
                }
            }

            if (Character.isDigit(c)) {
                temp = temp + c;
            }
            else if (c == '(') {
                stack.push("(");
            }
            else if (c == ')') {

                if (!temp.isEmpty()) {
                    result = result + temp + " ";
                    temp = "";
                }
                // pop until '('
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    result = result + stack.pop() + " ";
                }
                if (!stack.isEmpty()) stack.pop(); // remove '('
            }

            // If it's an operator (+, -, *, /)
            else if (c == '+' || c == '-' || c == '*' || c == '/') {

                if (!temp.isEmpty()) {
                    result = result + temp + " ";
                    temp = "";
                }
                // Pop all higher or equal operators first
                while (!stack.isEmpty() && !stack.peek().equals("(") &&
                        getPrec(stack.peek()) >= getPrec(Character.toString(c))) {
                    result = result + stack.pop() + " ";
                }
                stack.push(Character.toString(c));
            }

            prev = c;
        }

        if (!temp.isEmpty()) {
            result = result + temp + " ";
        }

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


            // If it's a space, push the number
            if (c == ' ') {
                if (!value.isEmpty()) {
                    stack.push(Integer.parseInt(value));
                    value = "";
                }
                continue;
            }

            // If number is negative
            if (c == '-' && value.isEmpty()
                    && (i + 1 < postfixExpr.length())
                    && Character.isDigit(postfixExpr.charAt(i + 1))) {
                value = "-";
                continue;
            }

            if (Character.isDigit(c)) {
                value = value + c;
            }
            else if (c == '+' || c == '-' || c == '*' || c == '/') {
                if (stack.getSize() < 2) break;

                int b = stack.pop();
                int a = stack.pop();
                int r = 0;

                if (c == '+') r = a + b;
                else if (c == '-') r = a - b;
                else if (c == '*') r = a * b;
                else if (c == '/') {
                    if (b != 0) r = a / b; // skip divide by zero
                }

                stack.push(r);
            }
        }

        if (!value.isEmpty()) {
            stack.push(Integer.parseInt(value));
        }

        if (stack.getSize() >= 1)
            return stack.pop();
        else
            return 0;
    }

    // TODO 4
    // helper method for toPostFix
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
