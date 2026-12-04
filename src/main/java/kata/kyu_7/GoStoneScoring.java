package kata.kyu_7;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


public class GoStoneScoring {
    public static void main(String[] args) {
        System.out.println(determineWinner(new char[][]{
                {'X', 'X', 'X', 'X'},
                {'X', 'X', 'X', 'X'},
                {'X', 'X', 'X', 'X'},
                {'X', 'X', 'X', 'X'}
        }));
    }

    public static GameScore determineWinner(char[][] board) {
        Map<Character, Integer> result = Map.of('W', 0, 'B', 0);

        for (char[] row : board) {
            for (char cell : row) {
                if (cell == 'W') {
                    result = new HashMap<>(result);
                    result.put('W', result.get('W') + 1);
                } else if (cell == 'B') {
                    result = new HashMap<>(result);
                    result.put('B', result.get('B') + 1);
                }
            }
        }
        return Objects.equals(result.get('W'), result.get('B')) ? new GameScore('T', result.get('W')) :
                (result.get('W') > result.get('B') ? new GameScore('W', result.get('W')) : new GameScore('B', result.get('B')));
    }

    public record GameScore(char winner, int count) {
    }
}
