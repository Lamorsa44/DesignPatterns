package creational.singleton;

import java.util.stream.IntStream;

public class Main {
    static void main() {
        final SingletonEnum singletonEnum = SingletonEnum.getInstance();
        final Singleton singleton = Singleton.getInstance();

        IntStream.range(0, 1000).parallel()
                .forEach(_ -> SingletonEnum.getInstance().shoutEquality(singletonEnum));
        IntStream.range(0, 1000).parallel()
                .forEach(_ -> Singleton.getInstance().shoutEquality(singleton));
        Thread.yield();
    }
}

enum SingletonEnum {
    INSTANCE;
    public static SingletonEnum getInstance() { return INSTANCE; }
    public void shoutEquality(SingletonEnum other) {
        System.out.println(INSTANCE == (other) ? "WOWEnum" : "BOOEnum");
    }
}

class Singleton {
    private static final Singleton instance = new Singleton();
    private Singleton() {}
    public static synchronized Singleton getInstance() { return instance; }

    void shoutEquality(Singleton other) {
        System.out.println(instance == (other) ? "WOW" : "BOO");
    }
}