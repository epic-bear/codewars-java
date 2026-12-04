package kata.kyu_7;

public class MindTheGap {
    public static void main(String[] args) {
        System.out.println(countMissingCarriages("ABZ"));
    }


    public static int countMissingCarriages(String train) {
        String abc = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        int end = abc.indexOf(train.substring(train.length()-1,train.length()));
        int count = 0;
        for (int i = 0; i <= end; i++) {
            if (!train.contains(String.valueOf(abc.charAt(i)))) {
                count++;
            }
        }
        return count;
    }
}
