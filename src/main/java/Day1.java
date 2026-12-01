import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 {
    public static void part1() {
        run(false);
    }

    public static void part2() {
        run(true);
    }

    private static void run(boolean part2) {
        Map<Integer, Integer> occurrences = new HashMap<>();
        List<Integer> input = Util.readInputInts();

        // count the number of occurrences of each value in the input
        for (int id : input) {
            occurrences.merge(id, 1, Integer::sum);
        }

        // find the 3 most common:

        // convert occurrences to a list of pairs
        List<Pair<Integer, Integer>> occurrencesList = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : occurrences.entrySet()) {
            occurrencesList.add(new Pair<>(entry.getKey(), entry.getValue()));
        }

        // sort this list by number of occurrences
        occurrencesList.sort(Comparator.comparing(Pair::right));

        // multiply the top 3 if part 1, bottom 3 if part 2. List is sorted ascending so we need the other end
        int accum = 1;
        if (part2) {
            for (int i = 0; i < 3; i++) {
                accum *= occurrencesList.get(i).left();
            }
        } else {
            for (int i = occurrencesList.size() - 1; i >= occurrencesList.size() - 3; i--) {
                accum *= occurrencesList.get(i).left();
            }
        }

        IO.println(accum);
    }
}
