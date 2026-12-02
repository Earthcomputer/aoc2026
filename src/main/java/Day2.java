import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Day2 {
    private static final String POSITIONS = "roygbv";
    private static final String SORTING_ORDER = "rvbgyo";

    public static void part1() {
        String input = Util.readInput().getFirst();
        int totalDistance = simulate(input);
        IO.println(totalDistance);
    }

    public static void part2() {
        String input = Util.readInput().getFirst();

        // sort in order of rvbgyo
        List<Character> chars = new ArrayList<>();
        for (int i = 0; i < input.length(); i++) {
            chars.add(input.charAt(i));
        }
        chars.sort(Comparator.comparing(SORTING_ORDER::indexOf));
        StringBuilder sb = new StringBuilder();
        for (Character c : chars) {
            sb.append(c);
        }
        input = sb.toString();

        int totalDistance = simulate(input);
        IO.println(totalDistance);
    }

    private static int simulate(String input) {
        // get initial robot position
        char robotPos = 'r';

        // for each next character, work out how far the robot needs to travel
        int totalDistance = 0;
        for (int i = 0; i < input.length(); i++) {
            char nextPos = input.charAt(i);
            totalDistance += distance(robotPos, nextPos);
            robotPos = nextPos;
        }
        return totalDistance;
    }

    private static int distance(char oldPos, char newPos) {
        // get index of old position
        int oldIndex = POSITIONS.indexOf(oldPos);

        // get index of new position
        int newIndex = POSITIONS.indexOf(newPos);

        // if new index is greater than old index, then just subtract them
        if (newIndex > oldIndex) {
            return newIndex - oldIndex;
        } else {
            // otherwise, you wrap around, so add 6
            return 6 + (newIndex - oldIndex);
        }
    }
}
