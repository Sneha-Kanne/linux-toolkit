public class Student {

    static int calculateTotal(int[] marks) {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public static void main(String[] args) {
        int[] marks = {85, 90, 78};

        int total = calculateTotal(marks);
        double average = total / 3.0;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}
