//
// Project: ExpressionEvaluation
// Author: Auri Durkop
// Purpose: generic stack using an array
//

package com.foothill;

import java.util.EmptyStackException;

public class GenericStack<E> {
    // Constants
    private static final int STACK_SIZE = 10;

    // Attributes
    private E[] list;
    private int top;

    public GenericStack() {
        list = (E[]) new Object[STACK_SIZE];
        top = 0;
    }

    // Methods

    public int getSize (){
        return top;
    }

    public E peek (){
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return list[top - 1];
    }

    public E pop (){
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        E o = list[--top];
        list[top] = null; // avoid memory leak
        return o;
    }

    public void push (E o){
        if (top >= STACK_SIZE) {
            throw new StackOverflowError("Stack is full");
        }
        list[top++] = o;

    }

    public boolean isEmpty (){
        return top == 0;
    }

}
