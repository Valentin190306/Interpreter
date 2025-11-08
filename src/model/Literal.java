package src.model;

import java.util.Stack;

public class Literal implements Expression {
    private final Boolean state;

    public Literal(boolean state) {
        this.state = state;
    }
    
    @Override
    public void interpret(Stack<Boolean> context) {
        context.push(state);
    }

    @Override
    public String toString() {
        return state.toString();
    }
}
