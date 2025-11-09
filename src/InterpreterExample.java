package src;

import src.model.Parser;
import src.model.Context;

public class InterpreterExample {
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  IMPLEMENTACIÓN DE PATRÓN INTERPRETER  ");
        System.out.println("========================================");

        System.out.println(" Expresión lógica: x AND y OR z");
        System.out.println(" Contexto: x(true), y(false), z(true)");

        Parser parser = new Parser("x AND NOT y OR z");

        Context context = new Context();
        context.setValue("x", true);
        context.setValue("y", false);
        context.setValue("z", true);

        System.out.println(" EVALUACIÓN ==> " + parser.chainToString()+ " := " + parser.evaluate(context));
    }
}
