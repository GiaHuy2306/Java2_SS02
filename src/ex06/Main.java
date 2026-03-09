package ex06;

import ex04.UserEx04;

public class Main {
    public static void main(String[] args) {
        UserEx04 user1 = new UserEx04("huy");

        UserProcessor processor = UserUtils::convertToUpperCase;

        String result = processor.process(user1);
        System.out.println(result);

    }
}
