package kata.kyu_8;

public class WhoAteTheCookie {
    public static void main(String[] args) {
        System.out.printf(cookie(2));
    }

    public static String cookie(Object x) {
        if (x instanceof String) {
            return "Who ate the last cookie? It was Zach!";
        } else if (x instanceof Number) {
            return "Who ate the last cookie? It was Monica!";
        } else {
            return "Who ate the last cookie? It was the dog!";
        }
    }
}
