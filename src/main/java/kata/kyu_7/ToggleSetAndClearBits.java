package kata.kyu_7;

public class ToggleSetAndClearBits {
    public static void main(String[] args) {

    }

    public static long toggleBit(long n, long position){
        return n ^ (1L << position);
    }

    public static long setBit (long n, long position){
        return n | (1L << position);
    }

    public static long clearBit (long n, long position){
        return n & ~(1L << position);
    }

    public static boolean isBitSet(long n, long position){
        return (n & (1L << position)) != 0;
    }

    public static long setMultipleBits(long n, long mask){
        return n | mask;
    }

    public static long clearMultipleBits(long n, long mask){
        return n & ~mask;
    }

    public static long toggleMultipleBits(long n, long mask){
        return n ^ mask;
    }
}
