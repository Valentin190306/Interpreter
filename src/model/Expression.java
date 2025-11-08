package src.model;

import java.util.Stack;

interface Expression {
    void interpret(Stack<Boolean> context) throws Exception ;
    String toString();
}