package ex03;

public class UserEx03 implements Authenticatable{
    String name;
    String password;

    UserEx03(String name, String password) {
        this.name = name;
        this.password = password;
    }

    @Override
    public String getPassword() {
        return password;
    }
}
