package kata.kyu_7;

import java.util.Arrays;

public class WASDMovements {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(getVector(new boolean[]{true, true, true, true})));
    }

    public static float[] getVector(boolean[] wasd) {
        float x = 0f;
        float y = 0f;

        if (wasd[0]) y += 1f;
        if (wasd[1]) x -= 1f;
        if (wasd[2]) y -= 1f;
        if (wasd[3]) x += 1f;

        float len = (float) Math.sqrt(x * x + y * y);
        if (len > 0f) {
            x /= len;
            y /= len;
        }

        return new float[]{x, y};
    }
}
