
package src.model;

import java.util.Stack;

public class Not implements Expression {
    private Boolean exp = null;

    @Override
    public void interpret(Stack<Boolean> context) throws Exception {
        this.exp = context.pop();
        try {
            context.push(!exp);
        } catch (Exception e) {
            throw new Exception("Evaluation failure: NOT " + exp.toString());
        }
    }

    @Override
    public String toString() {
        return "Evaluation: NOT " + exp.toString();
    }
}