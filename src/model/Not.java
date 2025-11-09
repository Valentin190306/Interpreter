
package src.model;

public class Not implements Expression {
    private final Expression right;

    public Not(Expression right) {
        this.right = right;
    }

    @Override
    public Boolean interpret(Context context) {
        return (!right.interpret(context));
    }

    @Override
    public String toString() {
        return "NOT " + right.toString();
    }
}