package src.model;

import java.util.HashMap;
import java.util.Map;

public class Context {
    private Map<String, Boolean> variables = new HashMap<>();
    
    public void setValue(String name, boolean value) {
        variables.put(name, value);
    }
    
    public boolean getValue(String name) {
        if (!variables.containsKey(name)) {
            throw new RuntimeException("Variable no definida: " + name);
        }
        return variables.get(name);
    }
}