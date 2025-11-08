package src;

import src.model.Parser;

public class InterpreterExample {
    public static void main(String[] args) {
        System.out.println("- true AND true - es " + new Parser("t AND t").evaluate());
    }
}
