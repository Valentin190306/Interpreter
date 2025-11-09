package src.model;

public class Parser {
    private String[] tokens;
    private int currentIndex = 0;
    private Expression root;
    
    public Parser(String w) {
        this.tokens = w.split(" ");
        this.root = parseExpression();
    }
    
    // Regla: Expression -> Term (OR Term)*
    private Expression parseExpression() {
        Expression left = parseTerm();
        
        while (currentIndex < tokens.length && tokens[currentIndex].equals("OR")) {
            currentIndex++; // consume "OR"
            Expression right = parseTerm();
            left = new Or(left, right);
        }
        
        return left;
    }
    
    // Regla: Term -> Factor (AND Factor)*
    private Expression parseTerm() {
        Expression left = parseFactor();
        
        while (currentIndex < tokens.length && tokens[currentIndex].equals("AND")) {
            currentIndex++; // consume "AND"
            Expression right = parseFactor();
            left = new And(left, right);
        }
        
        return left;
    }
    
    // Regla: Factor -> NOT Factor | Literal
    private Expression parseFactor() {
        String token = tokens[currentIndex++];
        
        if (token.equals("NOT")) {
            Expression exp = parseFactor();
            return new Not(exp);
        }
        else return new Literal(token);
    }
    
    public boolean evaluate(Context context) {
        return root.interpret(context);
    }

    public String chainToString() {
        return root.toString();
    }
}
