package ex02;

@FunctionalInterface
public interface PasswordValidator {
    boolean validate(String password);
}
