package behavioral.interpreter;

public class App {
    static void main() {
        var context = "hello world";
        System.out.println(new EndPoint().interpret(new StartCapital().interpret(context)));
    }
}
