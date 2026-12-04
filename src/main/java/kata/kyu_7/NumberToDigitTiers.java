package kata.kyu_7;

import java.util.Arrays;

public class NumberToDigitTiers {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(createArrayOfTiers(420)));
    }

    public static String[] createArrayOfTiers(int num) {
       String[] result = new String[String.valueOf(num).length()];
       for (int i = result.length - 1; i >= 0; i--) {
        result[i] = String.valueOf(num);
        num /= 10;
       }
        return result;
    }
}
