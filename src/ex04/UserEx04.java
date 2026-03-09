package ex04;

public class UserEx04 {
    private String username;

    public UserEx04(String username){
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String toString() {
        return username;
    }
}
