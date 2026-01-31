package behavioral.interpreter;

public class EndPoint implements Expression {
    @Override
    public String interpret(String context) {
        if (context.endsWith(".")) return context;
        return context + ".";
    }
}
