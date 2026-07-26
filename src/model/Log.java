package model;
public class Log {
    private String date;
    private String time;
    private String level;
    private String message;
    public Log() {
    }
    public Log(String date, String time, String level, String message) {
        this.date = date;
        this.time = time;
        this.level = level;
        this.message = message;
    }
    public String getDate() {
        return date;
    }
    public String getTime() {
        return time;
    }
    public String getLevel() {
        return level;
    }
    public String getMessage() {
        return message;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public void setTime(String time) {
        this.time = time;
    }
    public void setLevel(String level) {
        this.level = level;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    @Override
    public String toString() {
        return date + " " + time + " [" + level + "] " + message;
    }
}