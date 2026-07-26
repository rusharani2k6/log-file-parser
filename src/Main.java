import java.util.ArrayList;
import java.util.Scanner;

import model.Log;
import service.LogAnalyzer;
import service.LogReader;
import service.ReportGenerator;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LogReader reader = new LogReader();
        LogAnalyzer analyzer = new LogAnalyzer();
        ReportGenerator reportGenerator = new ReportGenerator();

        ArrayList<Log> logs = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("        LOG FILE PARSER");
            System.out.println("=================================");
            System.out.println("1. Read Log File");
            System.out.println("2. View All Logs");
            System.out.println("3. Search Log");
            System.out.println("4. Filter by Level");
            System.out.println("5. Generate Report");
            System.out.println("6. Search by Date");
            System.out.println("7. Statistics Dashboard");
            System.out.println("8. Most Frequent Error");
            System.out.println("9. Exit");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    logs = reader.readLogs("data/logs.txt");

                    if (logs.isEmpty()) {
                        System.out.println("\nNo logs loaded.");
                    } else {
                        System.out.println("\nLog file loaded successfully.");
                        System.out.println("Total Logs Loaded : " + logs.size());
                    }

                    break;

                case 2:

                    analyzer.displayLogs(logs);

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();

                    analyzer.searchLogs(logs, keyword);

                    break;

                case 4:

                    System.out.println("\nSelect Log Level");
                    System.out.println("1. INFO");
                    System.out.println("2. WARNING");
                    System.out.println("3. ERROR");

                    System.out.print("Enter your choice: ");
                    int levelChoice = sc.nextInt();

                    switch (levelChoice) {

                        case 1:
                            analyzer.filterByLevel(logs, "INFO");
                            break;

                        case 2:
                            analyzer.filterByLevel(logs, "WARNING");
                            break;

                        case 3:
                            analyzer.filterByLevel(logs, "ERROR");
                            break;

                        default:
                            System.out.println("Invalid Choice!");
                    }

                    break;

                case 5:

                    reportGenerator.generateReport(logs, "data/report.txt");

                    break;

                case 6:

                    sc.nextLine();

                    System.out.print("Enter Date (yyyy-mm-dd): ");
                    String date = sc.nextLine();

                    analyzer.searchByDate(logs, date);

                    break;

                case 7:

                    reportGenerator.showDashboard(logs);

                    break;

                case 8:

                    analyzer.mostFrequentError(logs);

                    break;

                case 9:

                    System.out.println("Thank you for using Log File Parser!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}