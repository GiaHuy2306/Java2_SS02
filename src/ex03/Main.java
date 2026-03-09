package ex03;

public class Main {
    public static void main(String[] args) {
        UserEx03 u1 = new UserEx03 ("Huy", "abc123");
        UserEx03 u2 = new UserEx03 ("Huy", "");

        System.out.println(u1.isAuthenticated());
        System.out.println(u2.isAuthenticated());

        System.out.println(Authenticatable.encrypt(u1.getPassword()));
        System.out.println(Authenticatable.encrypt(u2.getPassword()));
    }
}
