package kata.kyu_7;

import java.util.Arrays;

public class HowManyUniqueConsonants {
    public static void main(String[] args) {
        System.out.print(countConsonants("sillystring!!!"));
    }

    public static int countConsonants(String str) {
        return Math.toIntExact(Arrays.stream(str.toLowerCase().split(""))
                .filter(x -> !"aeiou".contains(x) && Character.isAlphabetic(x.charAt(0))).distinct().count());
    }
}
