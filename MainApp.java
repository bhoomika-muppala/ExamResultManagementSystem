import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ResultEntry entry = new ResultEntry();
        ResultReport report = new ResultReport();

        while (true) {
            System.out.println("\n=== Exam Result Management System ===");
            System.out.println("1. Add Exam Result");
            System.out.println("2. View All Results");
            System.out.println("3. View Top Scorers");
            System.out.println("4. View Pass/Fail List");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    System.out.print("Enter Grade: ");
                    sc.nextLine();
                    String grade = sc.nextLine();

                    Result r = new Result(name, subject, marks, grade);
                    entry.addResult(r);
                    break;

                case 2:
                    report.viewAllResults();
                    break;

                case 3:
                    report.viewTopScorers();
                    break;

                case 4:
                    report.viewPassFailList();
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
