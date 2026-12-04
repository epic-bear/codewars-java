package kata.kyu_7;

public class ConvertingFromBase10To16DareYou {
    public static void main(String[] args) {
        System.out.println(convertToHex(256)); // 0
    }

    public static String convertToHex(int a) {
        if (a == 0) return "0";

        String result = "";
        char[] hexChars = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

        while (a > 0) {
            int remainder = a % 16;
            result = hexChars[remainder] + result;
            a = a / 16;
        }
        return String.format("0x%s", result);
    }
}
