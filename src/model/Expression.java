package src.model;

public interface Expression {
    Boolean interpret(Context context);
    String toString();
}