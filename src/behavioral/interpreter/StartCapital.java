package behavioral.interpreter;

public class StartCapital implements Expression {
    @Override
    public String interpret(String context) {
        if (Character.isUpperCase(context.charAt(0))) return context;
        return context.substring(0, 1).toUpperCase() + context.substring(1);
    }
}
