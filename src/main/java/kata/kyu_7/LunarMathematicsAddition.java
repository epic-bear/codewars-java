package kata.kyu_7;

public class LunarMathematicsAddition {
    public static void main(String[] args) {
        System.out.println(add(4, 5));
    }

    public static long add(long number1, long number2) {
        String[] result = number1 >= number2 ? String.valueOf(number1).split("") : String.valueOf(number2).split("");
        String[] min = number1 < number2 ? ("0".repeat(result.length - String.valueOf(number1).length()) + number1).split("")
                : ("0".repeat(result.length - String.valueOf(number2).length()) + number2).split("");

        for (int i = 0; i < result.length; i++) {
            result[i] = String.valueOf(Math.max(Integer.parseInt(result[i]), Integer.parseInt(min[i])));
        }
        return Long.parseLong(String.join("", result));
    }
}
