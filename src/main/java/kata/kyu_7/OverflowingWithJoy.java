package kata.kyu_7;

public class OverflowingWithJoy {
    public static void main(String[] args) {
        System.out.println(multiply(23, 45));
    }

    public static int multiply(int a, int b) {
            return Math.multiplyExact(a, b);
    }
}
