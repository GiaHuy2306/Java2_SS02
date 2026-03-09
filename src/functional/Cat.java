package functional;

public class Cat implements IFunctional {
    @Override
    public int number (int a, int b) {
        return a - b;
    }
}
