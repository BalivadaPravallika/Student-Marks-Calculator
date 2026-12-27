import java.util.Scanner;

public class StudentMarksCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter Maths marks: ");
        double maths = sc.nextDouble();

        System.out.print("Enter Science marks: ");
        double science = sc.nextDouble();

        System.out.print("Enter English marks: ");
        double english = sc.nextDouble();

        double total = maths + science + english;
        double percentage = total / 300 * 100;

        System.out.println("Student: " + name);
        System.out.println("Total: " + total + "/300");
        System.out.printf("Percentage: %.2f%%%n", percentage);

        sc.close();
    }
}
