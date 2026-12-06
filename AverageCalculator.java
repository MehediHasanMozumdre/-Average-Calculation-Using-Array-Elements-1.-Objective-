import java.util.Scanner;

public class AverageCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] marks = new int[5];
        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter value: ");
            marks[i] = input.nextInt();

            total = total + marks[i];
        }

        double average = (double) total / marks.length;

        System.out.println("Total = " + total);
        System.out.println("Average = " + average);

        input.close();
    }
}

