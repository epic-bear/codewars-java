package kata.kyu_7;

public class NumbersWithDOccurencesOfDigitD {
    public static void main(String[] args) {
        System.out.println(isDD(122));
    }

    public static boolean isDD(int n) {
        String str = String.valueOf(n);
        for (int i = 0; i < str.length(); i++) {
            if (str.length() - str.replaceAll(String.valueOf(str.charAt(i)), "").length() == Integer.parseInt(String.valueOf(str.charAt(i)))) {
                return true;
            }
        }
        return false;
    }
}
