package functional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        IColorable obj = new Shape();

        obj.printColor("red");
        obj.draw();

        IColorable.erase();

        // Lamba expression: là cú pháp viết gọn của 1
        IFunctional sum = (a, b) -> a+b;
        int result = sum.number(1, 2);
        System.out.println(result);

        // Trước Java 8
        IFunctional i1 = new Cat();

        Comparator<Cat> com1 = (c1, c2) -> 1;
        Comparator<Cat> com2 = (c2, c1) -> 1;
        Collections.sort(new ArrayList<Cat>(), (o1, o2) -> 1);

        int[] arr = {1, 2, 3, 4, 5};

        Arrays.stream(arr).map(value -> value*value).forEach(System.out::println);
    }

    @FunctionalInterface
    interface Consumer<T> {
        void accept(T t);
    }

    @FunctionalInterface
    interface Function<T, R> {
        R apply(T t);
    }

    @FunctionalInterface
    interface Supplier<T> {
        T get();
    }

    @FunctionalInterface
    interface Predicate<T> {
        boolean test(T t);
    }
}
