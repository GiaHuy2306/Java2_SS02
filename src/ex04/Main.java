package ex04;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        List<UserEx04> users = new ArrayList<>();
        users.add(new UserEx04 ("Nguyễn"));
        users.add(new UserEx04("Huy"));
        users.add(new UserEx04("Tuấn"));

        Function<UserEx04, String> getUsername = UserEx04::getUsername;

        for(UserEx04 user : users){
            System.out.println(getUsername.apply(user));
        }

        System.out.println();

        Consumer<String> printUser = System.out::println;
        users.stream().map(UserEx04::getUsername).forEach(printUser);

        System.out.println();

        Function<String, UserEx04> createUser = UserEx04::new;
        UserEx04 u4 = createUser.apply("Công");
        System.out.println(u4.getUsername());
    }
}
