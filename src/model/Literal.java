package src.model;

public class Literal implements Expression {
    private String id;

    public Literal(String id) {
        this.id = id;
    }
    
    @Override
    public Boolean interpret(Context context) {
        return context.getValue(id);
    }

    @Override
    public String toString() {
        return id.toString();
    }
}
