package ex02;

public class Main {
    public static void main(String[] args) {
        PasswordValidator passwordValidator = password -> password.length() >= 8;

        System.out.println(passwordValidator.validate("12345678"));
        System.out.println(passwordValidator.validate("1234"));
    }
}
