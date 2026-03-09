package ex01;

public class User {
    String name;
    int age;
    String role;

    User(String name, int age, String role) {
        this.name = name;
        this.age = age;
        this.role = role;
    }

    @Override
    public String toString() {
        return "User: " + "name=" + name + ", age=" + age + ", role=" + role;
    }
}
