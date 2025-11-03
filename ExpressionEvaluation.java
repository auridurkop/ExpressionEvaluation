//
// Project: ExpressionEvaluation
// TODO 1
// Author: [your name]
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
        // fill in
    }

    // converts postfix expression passed in
    // returns the resulting value
    public static int evalPostFix(String postfixExpr) {
        // TODO 3
        // fill in
    }

    // TODO 4
    // add any utility methods (if any) here
}

// TODO 5
/*
Paste output here
*/
