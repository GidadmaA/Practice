import java.util.Scanner;

/**
 * SafeInput - a small library of static methods for robust console input.
 * This is for console input only; DO NOT use Scanner to read text files.
 */
public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retVal = "";
        do {
            System.out.print(prompt + ": ");
            retVal = pipe.nextLine().trim();
            if (retVal.length() == 0) {
                System.out.println("Input cannot be blank. Try again.");
            }
        } while (retVal.length() == 0);
        return retVal;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retVal;
        do {
            System.out.print(prompt + ": ");
            retVal = pipe.nextLine().trim();
            if (!retVal.matches(regEx)) {
                System.out.println("Input does not match required pattern. Try again.");
            }
        } while (!retVal.matches(regEx));
        return retVal;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retVal = 0;
        boolean done = false;
        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine();
                done = true;
            } else {
                String trash = pipe.nextLine();
                System.out.println("You must enter an integer: " + trash);
            }
        } while (!done);
        return retVal;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal;
        do {
            retVal = getInt(pipe, prompt + " [" + low + " - " + high + "]");
            if (retVal < low || retVal > high) {
                System.out.println("Input out of range. Try again.");
            }
        } while (retVal < low || retVal > high);
        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String resp;
        do {
            System.out.print(prompt + " [Y/N]: ");
            resp = pipe.nextLine().trim().toUpperCase();
            if (!(resp.equals("Y") || resp.equals("N"))) {
                System.out.println("Please enter Y or N.");
            }
        } while (!(resp.equals("Y") || resp.equals("N")));
        return resp.equals("Y");
    }
}

