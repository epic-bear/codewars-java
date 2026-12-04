package kata.kyu_7;

import java.util.function.IntUnaryOperator;

public class JavaFunctionalProgrammongPart3 {
    public static void main(String[] args) {
        System.out.println();
    }

    public static class AdderFactory {
        public static IntUnaryOperator create(int addTo) {
              return x -> x + addTo;
        }
    }
}
