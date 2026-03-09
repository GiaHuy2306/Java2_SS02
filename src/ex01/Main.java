package ex01;

public class Main {
    @FunctionalInterface
    interface Predicate {
        boolean test(String role);
    }

    @FunctionalInterface
    interface Function<T, R> {
        R apply(T t);
    }

    @FunctionalInterface
    interface Consumer<T> {
        void accept(T t);
    }

    @FunctionalInterface
    interface Supplier<T> {
        T get();
    }
    public static void main(String[] args) {
        User user1 = new User("Huy", 18, "Admin");
        User user2 = new User("Ngầu", 18, "User");

        // Kiểm tra có phải Admin ko
        Predicate predicate = (role) -> role.equals("Admin");
        System.out.println(predicate.test(user1.role));
        System.out.println(predicate.test(user2.role));

        System.out.println();

        // Chuyển đổi thông tin user
        Function<User, String> getUserName = user -> user.name;
        System.out.println(getUserName.apply(user1));
        System.out.println(getUserName.apply(user2));

        Consumer<User> printUser = System.out::println;
        printUser.accept(user1);
        printUser.accept(user2);

        Supplier<User> createUser = () -> new User("Tuấn", 18, "Admin");
        System.out.println(createUser.get().toString());
    }
}
