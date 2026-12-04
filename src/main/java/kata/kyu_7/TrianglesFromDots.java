package kata.kyu_7;

import java.math.BigInteger;

public class TrianglesFromDots {
    public static void main(String[] args) {
        System.out.println(numberOfDots(BigInteger.valueOf(6L)));
    }

    public static BigInteger numberOfDots(BigInteger n) {
        return n.multiply(n.add(BigInteger.ONE)).divide(BigInteger.TWO);
    }

}
