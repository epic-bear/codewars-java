package kata.kyu_7;

import java.util.List;
import java.util.ArrayList;

public class SumItContinuously {
    public static void main(String[] args) {
        System.out.println(add(List.of(1, 2, 3, 4, 5)));
    }

    public static List<Integer> add(List<Integer> list) {
        List<Integer> result = new ArrayList<>();
        list.forEach(num -> result.add(result.isEmpty() ? num : num + result.get(result.size() - 1)));
        return result;
    }
}
