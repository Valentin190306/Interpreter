package src.model;

import java.util.ArrayList;
import java.util.Stack;

public class Parser {
    private ArrayList<Expression> parseTree = new ArrayList<Expression>();

    public Parser(String w) {
        try {
            for (String token : w.split(" ")) {
                if      (token.equals("AND"))   parseTree.add(new And());
                else if (token.equals("OR"))    parseTree.add(new Or());
                else if (token.equals("NOT"))   parseTree.add(new Not());
                else if (token.equals("t"))     parseTree.add(new Literal(true));
                else if (token.equals("f"))     parseTree.add(new Literal(false));
                else                            parseTree.add(new Literal(Boolean.valueOf(token)));
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }   
    }

    public boolean evaluate() {
        Stack<Boolean> context = new Stack<Boolean>();
        try {
            for (Expression e : parseTree) {
                e.interpret(context);
            }
            return context.pop();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;        
    }
}
