package kata.kyu_7;

public class IntegerPrimitiveDataTypes {
    public static void main(String[] args) {
        System.out.println(determineType("-5745621829365"));
    }

    public static String determineType(String number) {
        try {
            long num = Long.parseLong(number);
            if (num >= Byte.MIN_VALUE && num <= Byte.MAX_VALUE) {
                return "byte";
            } else if (num >= Short.MIN_VALUE && num <= Short.MAX_VALUE) {
                return "short";
            } else if (num >= Integer.MIN_VALUE && num <= Integer.MAX_VALUE) {
                return "int";
            } else {
                return "long";
            }
        } catch (NumberFormatException e) {
            return "none";
        }
    }
}
