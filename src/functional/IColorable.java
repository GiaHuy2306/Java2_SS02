package functional;

public interface IColorable {
    String  RED = "abcxyz";

    void printColor(String color);

    // Java 8
    default void draw() { // Ko bắt buộc lớp con kế thừa
        System.out.println("Tô màu");
    }

    static void erase() {
        System.out.println("Xóa");
    }

    // Java 9
    private void toStr() {} // Chỉ cho phép truy cập nội bộ
}
