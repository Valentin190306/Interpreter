package src.model;

public class Or implements Expression {
    private final Expression left, right;

    public Or(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public Boolean interpret(Context context) {
        return (left.interpret(context) || right.interpret(context));
    }

    @Override
    public String toString() {
        return left.toString() + " OR " + right.toString();
    }
}
