package kata.kyu_7;

import java.util.Map;
import java.util.OptionalInt;
import java.util.TreeMap;

public class HighestValuePyramid {
    public static void main(String[] args) {
        System.out.println(pyramid(new int[]{1, 1, 1, 2, 2, 2, 3, 3, 3}));
    }

    public static OptionalInt pyramid(int[] stones) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int stone : stones) {
            map.put(stone, map.getOrDefault(stone, 0) + 1);
        }
        int sum = 0;
        int layer = 3;
        while (layer >= 1) {
            for (Map.Entry <Integer, Integer> entry : map.descendingMap().entrySet()) {
                if (entry.getValue() >= layer) {
                    sum += entry.getKey() * layer;
                    map.remove(entry.getKey());
                    layer--;
                    break;
                }
            }
        }
        return layer == 0 ? OptionalInt.of(sum)  : OptionalInt.empty() ;
    }
}
