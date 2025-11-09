package src.model;

public class And implements Expression {
    private Expression left, right;

    public And(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public Boolean interpret(Context context) {
        return (left.interpret(context) && right.interpret(context));
    }

    @Override
    public String toString() {
        return left.toString() + " AND " + right.toString();
    }
}
