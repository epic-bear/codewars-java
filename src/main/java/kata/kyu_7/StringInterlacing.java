package kata.kyu_7;

public class StringInterlacing {
    public static void main(String[] args) {
        System.out.println(interlace("Gimme", "some lovin'")); // Output: a1b2c3
    }

    public static String interlace(String first, String second) {
        first = first.replace(" ", "");
        second = second.replace(" ", "");
        String result = "";
        int max = Math.max(first.length(), second.length());
        if (max > first.length()) {
            return interlace(second, first);
        }
        for (int i = 0, j = 0, x = 0; x < max; x++) {
            result += first.charAt(i);
            result += second.charAt(j);
            i = i < first.length() - 1 ? i + 1 : 0;
            j = j < second.length() - 1 ? j + 1 : 0;
        }
        return result;
    }
}
