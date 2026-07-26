package service;

import model.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class LogAnalyzer {

    // Display all logs
    public void displayLogs(ArrayList<Log> logs) {

        if (logs.isEmpty()) {
            System.out.println("No logs available. Please read the log file first.");
            return;
        }

        System.out.println("\n========== ALL LOGS ==========");

        for (Log log : logs) {
            System.out.println(log);
        }

        System.out.println("==============================");
    }

    // Search logs
    public void searchLogs(ArrayList<Log> logs, String keyword) {

        if (logs.isEmpty()) {
            System.out.println("No logs available. Please read the log file first.");
            return;
        }

        boolean found = false;

        System.out.println("\n====== SEARCH RESULTS ======");

        for (Log log : logs) {

            if (log.getMessage().toLowerCase().contains(keyword.toLowerCase())
                    || log.getLevel().toLowerCase().contains(keyword.toLowerCase())) {

                System.out.println(log);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching logs found.");
        }

        System.out.println("============================");
    }

    // Filter by log level
    public void filterByLevel(ArrayList<Log> logs, String level) {

        if (logs.isEmpty()) {
            System.out.println("No logs available. Please read the log file first.");
            return;
        }

        boolean found = false;

        System.out.println("\n====== " + level + " LOGS ======");

        for (Log log : logs) {

            if (log.getLevel().equalsIgnoreCase(level)) {

                System.out.println(log);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No " + level + " logs found.");
        }

        System.out.println("===========================");
    }

    // Search by Date
    public void searchByDate(ArrayList<Log> logs, String date) {

        if (logs.isEmpty()) {
            System.out.println("No logs available. Please read the log file first.");
            return;
        }

        boolean found = false;

        System.out.println("\n========== LOGS ON " + date + " ==========");

        for (Log log : logs) {

            if (log.getDate().equals(date)) {

                System.out.println(log);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No logs found for this date.");
        }

        System.out.println("==========================================");
    }

    // Most Frequent Error
    public void mostFrequentError(ArrayList<Log> logs) {

        if (logs.isEmpty()) {
            System.out.println("No logs available. Please read the log file first.");
            return;
        }

        HashMap<String, Integer> errorMap = new HashMap<>();

        for (Log log : logs) {

            if (log.getLevel().equalsIgnoreCase("ERROR")) {

                String message = log.getMessage();

                errorMap.put(message, errorMap.getOrDefault(message, 0) + 1);
            }
        }

        if (errorMap.isEmpty()) {

            System.out.println("No ERROR logs found.");
            return;
        }

        String frequentError = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : errorMap.entrySet()) {

            if (entry.getValue() > maxCount) {

                maxCount = entry.getValue();
                frequentError = entry.getKey();
            }
        }

        System.out.println("\n========================================");
        System.out.println("         MOST FREQUENT ERROR");
        System.out.println("========================================");
        System.out.println("Error Message : " + frequentError);
        System.out.println("Occurrences   : " + maxCount);
        System.out.println("========================================");
    }
}