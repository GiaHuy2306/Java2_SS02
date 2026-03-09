package ex06;

import ex04.UserEx04;

@FunctionalInterface
public interface UserProcessor {
    String process(UserEx04 u);
}
