package kata.kyu_7;

import java.util.Arrays;

public class UltimateArrayReverser {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(reverse(new String[]{"I", "like", "big", "butts", "and", "I", "cannot", "lie!"})));
    }

    public static String[] reverse(String[] a) {
        int[] lengthes = Arrays.stream(a).mapToInt(String::length).toArray();
        String text = new StringBuilder(String.join("", a)).reverse().toString();
        String[] result = new String[a.length];
        int index = 0;
        int start = 0;
        for (int length : lengthes) {
            result[index++] = text.substring(start, start + length);
            start += length;
        }
        return result;
    }
}
