//
// Project: ExpressionEvaluation
// TODO 1
// Author: Auri Durkop
//

package com.foothill;

public class GenericStack<E> {
    // Constants
    private static final int STACK_SIZE = 10;

    // Attributes
    private E[] list;
    private int size;

    public GenericStack() {
        list = (E[]) new Object[STACK_SIZE];
        size = 0;
    }

    // Methods

    public int getSize (){
        return size;
    }

    public E peek (){
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return list[size - 1];
    }

    public E pop (){
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        E o = list[--size];
        list[size] = null; // avoid memory leak
        return o;
    }

    public void push (E o){
        if (size >= STACK_SIZE) {
            throw new IllegalStateException("Stack is full");
        }
        list[size++] = o;

    }

    public boolean isEmpty (){
        return size == 0;
    }

}
