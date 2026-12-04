package kata.kyu_6;

import java.util.Arrays;

public class TheWalker {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solve(12, 20, 18, 45, 30, 60)));
    }

    public static int[] solve(int a, int b, int c, int alpha, int beta, int gamma) {
        double oa = Math.toRadians(alpha);
        double ab = Math.toRadians(90 + beta);
        double bc = Math.toRadians(180 + gamma);

        double x = a * Math.cos(oa) + b * Math.cos(ab) + c * Math.cos(bc);
        double y = a * Math.sin(oa) + b * Math.sin(ab) + c * Math.sin(bc);

        int distance = (int) Math.round(Math.hypot(x, y));

        double angle = Math.toDegrees(Math.atan2(y, x));
        if (angle < 0) {
            angle += 360;
        }

        int degrees = (int) angle;
        double minutesRaw = (angle - degrees) * 60;
        int minutes = (int) minutesRaw;
        int seconds = (int) ((minutesRaw - minutes) * 60);

        return new int[] {distance, degrees, minutes, seconds};
    }
}
