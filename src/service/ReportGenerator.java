package service;

import model.Log;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ReportGenerator {

    public void generateReport(ArrayList<Log> logs, String filePath) {

        int info = 0;
        int warning = 0;
        int error = 0;

        for (Log log : logs) {

            switch (log.getLevel().toUpperCase()) {

                case "INFO":
                    info++;
                    break;

                case "WARNING":
                    warning++;
                    break;

                case "ERROR":
                    error++;
                    break;
            }
        }

        double errorPercentage = 0;

        if (!logs.isEmpty()) {
            errorPercentage = (error * 100.0) / logs.size();
        }

        try {

            FileWriter writer = new FileWriter(filePath);

            writer.write("=========== LOG REPORT ===========\n");
            writer.write("Total Logs      : " + logs.size() + "\n");
            writer.write("INFO Logs       : " + info + "\n");
            writer.write("WARNING Logs    : " + warning + "\n");
            writer.write("ERROR Logs      : " + error + "\n");
            writer.write(String.format("Error Percentage: %.2f%%\n", errorPercentage));
            writer.write("==================================");

            writer.close();

            System.out.println("\nReport generated successfully.");
            System.out.println("Saved to : " + filePath);

        } catch (IOException e) {

            System.out.println("Error generating report.");
        }
    }

    // Statistics Dashboard
    public void showDashboard(ArrayList<Log> logs) {

        if (logs.isEmpty()) {
            System.out.println("No logs available. Please read the log file first.");
            return;
        }

        int info = 0;
        int warning = 0;
        int error = 0;

        for (Log log : logs) {

            switch (log.getLevel().toUpperCase()) {

                case "INFO":
                    info++;
                    break;

                case "WARNING":
                    warning++;
                    break;

                case "ERROR":
                    error++;
                    break;
            }
        }

        double errorPercentage = (error * 100.0) / logs.size();

        System.out.println("\n========================================");
        System.out.println("         LOG STATISTICS DASHBOARD");
        System.out.println("========================================");
        System.out.println("Total Logs        : " + logs.size());
        System.out.println("INFO Logs         : " + info);
        System.out.println("WARNING Logs      : " + warning);
        System.out.println("ERROR Logs        : " + error);
        System.out.printf("Error Percentage  : %.2f%%\n", errorPercentage);
        System.out.println("========================================");
    }
}