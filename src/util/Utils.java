package util;

public class Utils {

    public static void printLine() {
        System.out.println("====================================================");
    }

    public static void printTitle(String title) {
        printLine();
        System.out.println("\t" + title);
        printLine();
    }

    public static void printMessage(String message) {
        System.out.println(message);
    }

}