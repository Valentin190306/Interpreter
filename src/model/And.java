package src.model;

import java.util.Stack;

public class And implements Expression {
    private Boolean rightExp = null;
    private Boolean leftExp = null;

    @Override
    public void interpret(Stack<Boolean> context) throws Exception {
        this.rightExp = context.pop();
        this.leftExp = context.pop();
        try {
            context.push(leftExp && rightExp);
        } catch (Exception e) {
            throw new Exception("Evaluation failure: " + leftExp.toString() + " AND " + rightExp.toString());
        }
    }

    @Override
    public String toString() {
        return "Evaluation: " + leftExp.toString() + " AND " + rightExp.toString();
    }
}
