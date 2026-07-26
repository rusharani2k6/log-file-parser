package service;

import model.Log;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class LogReader {

    public ArrayList<Log> readLogs(String filePath) {

        ArrayList<Log> logs = new ArrayList<>();

        try {

            BufferedReader br = new BufferedReader(new FileReader(filePath));

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(" ", 4);

                if (parts.length == 4) {

                    String date = parts[0];
                    String time = parts[1];
                    String level = parts[2];
                    String message = parts[3];

                    Log log = new Log(date, time, level, message);

                    logs.add(log);
                }
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error reading log file: " + e.getMessage());

        }

        return logs;
    }
}