package kata.kyu_7;

import java.util.Arrays;

public class SwapPairsInArray {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(swapp(new Object[][]{{1,0},{0,1}})));
    }

    public static Object[][][] swapp(Object[][] input) {
        Object[][] outp = new Object[input.length][];
        for (int i = 0; i < input.length; i++) {
            outp[i] = input[i].clone();
        }

        for (Object[] oe : outp) {
            Object temp = oe[0];
            oe[0] = oe[1];
            oe[1] = temp;
        }
        return new Object[][][]{input, outp};
    }
}
