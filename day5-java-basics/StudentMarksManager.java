import java.util.Scanner;

public class StudentMarksManager {

    static double calculateAverage(int m1, int m2, int m3) {
        return (m1 + m2 + m3) / 3.0;
    }

    static String calculateGrade(double average) {
        if (average >= 90) return "A";
        else if (average >= 75) return "B";
        else if (average >= 50) return "C";
        else return "Fail";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String choice;

        do {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks for 3 subjects: ");
            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();
            sc.nextLine();

            if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100) {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
            } else {
                int total = m1 + m2 + m3;
                double average = calculateAverage(m1, m2, m3);

                System.out.println("\nStudent: " + name);
                System.out.println("Total: " + total);
                System.out.println("Average: " + average);
                System.out.println("Grade: " + calculateGrade(average));
            }

            System.out.print("\nAdd another student? (yes/no): ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        sc.close();
        System.out.println("Program ended.");
    }
}
