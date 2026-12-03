import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AcademicAnalyzer {
    public static void main(String[] args) {

        Menu.showWelcome();

        Course[] courses = new Course[50];
        int count = 0;

        Scanner s = new Scanner(System.in);
        boolean running = true;

        while (running) {
            Menu.showMenu();
            System.out.print("Enter choice (1, 2, or 0): ");
            int selection = s.nextInt();

            switch (selection) {
       
       case 1:
                    s.nextLine(); 

                    System.out.print("Enter Course Name: ");
                    String name = s.nextLine();

                    System.out.print("Enter Total Classes: ");
                    int total = s.nextInt();

                    System.out.print("Enter Attended Classes: ");
                    int attended = s.nextInt();

                    System.out.print("Enter Tutorial-1 Mark (0-10): ");
                    double t1 = s.nextDouble();

                    System.out.print("Enter Tutorial-2 Mark (0-10): ");
                    double t2 = s.nextDouble();

                    if (total <= 0 || attended < 0 || attended > total) {
                        System.out.println("Error: Invalid attendance numbers!");
                    } else if (t1 < 0 || t1 > 10 || t2 < 0 || t2 > 10) {
                        System.out.println("Error: Tutorial marks must be between 0 and 10!");
                    } else {
                        courses[count] = new Course(name, total, attended, t1, t2);
                        count++;
                        
                        try {
                            FileWriter writer = new FileWriter("Academic_Risk_Report.txt");
                            writer.write("--- SEMESTER ACADEMIC REPORT ---\n");
                            for (int i = 0; i < count; i++) {
                                writer.write(courses[i].getReportLine() + "\n");
                            }
                            writer.close();
                            System.out.println("Course added & saved to Academic_Risk_Report.txt!");
                        } catch (IOException e) {
                            System.out.println("Could not save file.");
                        }
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No courses added yet.");
                    } else {
                        System.out.println("\n--- ACADEMIC STATUS ---");
                        for (int i = 0; i < count; i++) {
                            courses[i].getInfo();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using Academic Analyzer. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option! Please enter 1, 2, or 0.");
            }
        }
        s.close();
    }
}