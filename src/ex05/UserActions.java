package ex05;

public interface UserActions {
    default void logActivity(String activity) {
        System.out.println("Log User: " + activity);
    };
}
