package src.model;

import java.util.Stack;

public class Or implements Expression {
    private Boolean leftExp = null;
    private Boolean rightExp = null;

    @Override
    public void interpret(Stack<Boolean> context) throws Exception {
        this.leftExp = context.pop();
        this.rightExp = context.pop();
        try {
            context.push(leftExp || rightExp);
        } catch (Exception e) {
            throw new Exception(this.toString());
        }
    }

    @Override
    public String toString() {
        return "Evaluation failure: " + leftExp.toString() + " OR " + rightExp.toString();
    }
}
