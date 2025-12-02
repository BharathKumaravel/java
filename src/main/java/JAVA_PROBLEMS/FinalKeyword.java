package JAVA_PROBLEMS;


final class call {
    final int x = 10;

    final void show() {
        System.out.println(x);
        System.out.println("Final method");
    }
}

public class FinalKeyword {
    public static void main(String[] args) {
        call obj = new call();
        obj.show();
    }
}