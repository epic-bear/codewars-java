package kata.kyu_7;

import java.util.stream.Stream;

public class BullAndCowl {
    public static void main(String[] args) {
        BullsAndCows bullsAndCows = new BullsAndCows(7536);
        System.out.println(bullsAndCows.compareWith(1111));

    }

    public static class BullsAndCows {
        private String secretNumber;
        private boolean won = false;
        private int turns = 0;

        public BullsAndCows(int n) {
            long count = Stream.of(String.valueOf(n).split("")).distinct().count();
            validate(n, count);
            this.secretNumber = String.valueOf(n);
        }

        public String compareWith(int n) throws IllegalArgumentException {
            int bulls = 0;
            int cows = 0;
            if (won) {
                return "You already won!";
            }

            String guess = String.valueOf(n);
            long count = Stream.of(guess.split("")).distinct().count();
            if (turns + 1 > 8) {
                return "Sorry, you're out of turns!";
            }
            validate(n, count);

            ++turns;

            if (guess.equals(secretNumber)) {
                won = true;
                return "You win!";
            }
            for (int i = 0; i < secretNumber.length(); i++) {
                if (guess.charAt(i) == secretNumber.charAt(i)) {
                    bulls++;
                } else if (secretNumber.contains(String.valueOf(guess.charAt(i)))) {
                    cows++;
                }
            }
            String bullsString = bulls == 1 ? "bull" : "bulls";
            String cowsString = cows == 1 ? "cow" : "cows";
            return String.format("%d %s and %d %s", bulls, bullsString, cows, cowsString);
        }

        private static void validate(int n, long count) {
            if (n <= 1000 || n >= 9999 || count != 4) {
                throw new IllegalArgumentException();
            }
        }
    }
}
