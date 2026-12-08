package coursework;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Repeat {
    int value();
}

record Person(String name, int age) {
    @Override
    public String toString() {
        return name + ", возраст: " + age;
    }
}

final class DemoMethods {
    @Repeat(3)
    public String publicMethod1(String text) {
        return "publicMethod1: " + text;
    }

    public String publicMethod2(int number) {
        return "publicMethod2: " + number;
    }

    @Repeat(2)
    protected String protectedMethod1(String text, int number) {
        return "protectedMethod1: text=" + text + ", number=" + number;
    }

    @Repeat(3)
    protected String protectedMethod2(double value, boolean enabled) {
        return "protectedMethod2: value=" + value + ", enabled=" + enabled;
    }

    @Repeat(2)
    private String privateMethod1(Person person) {
        return "privateMethod1: person=" + person;
    }

    @Repeat(1)
    private String privateMethod2(String text, int number, Person person) {
        return "privateMethod2: text=" + text + ", number=" + number + ", person=" + person;
    }
}
