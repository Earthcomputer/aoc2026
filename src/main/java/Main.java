import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        // select the day
        IO.print("Enter the day: ");
        int day = Integer.parseInt(scanner.nextLine());

        // select the part
        IO.print("Enter the part: ");
        int part = Integer.parseInt(scanner.nextLine());

        // call the method for each day depending on the input
        switch (day) {
            case 1 -> {
                if (part == 1) {
                    Day1.part1();
                } else {
                    Day1.part2();
                }
            }
            case 2 -> {
                if (part == 1) {
                    Day2.part1();
                } else {
                    Day2.part2();
                }
            }
        }
    }
}
