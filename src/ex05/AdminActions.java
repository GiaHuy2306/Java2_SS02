package ex05;

public interface AdminActions {
    default void logActivity(String activity) {
        System.out.println("Log Admin: " + activity);
    };
}
