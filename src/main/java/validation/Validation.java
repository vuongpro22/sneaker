package validation;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Validation {

    private static final Scanner in = new Scanner(System.in);

    public int checkInputIntLimit(int min, int max) {
        while (true) {
            String input = in.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println("Non empty !");
            } else if (!input.matches("\\d+")) {
                System.err.println("Invalid input. Please enter a valid number.");
                System.out.print("Enter again: ");
                continue;
            }
            try {
                int result = Integer.parseInt(input);
                if (result < min || result > max) {
                    System.err.println("Please input number in range [" + min + ", " + max + "]");
                    System.out.print("Enter again: ");
                } else {
                    return result;
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid number format. Please enter a valid number.");
                System.out.print("Enter again: ");
            }
        }
    }

    public static String getValue(String s) {
        Scanner sc = new Scanner(System.in);
        System.out.print(s);
        return sc.nextLine();
    }

//    public static String checkInputString() {
//        while (true) {
//            String result = in.nextLine().trim();
//            if (result.isEmpty()) {
//                System.err.println("Not empty");
//                System.out.print("Enter again: ");
//            } else {
//                return result;
//            }
//        }
//    }
    public int checkInputInt(String s, String msg) {
        int num = 0;
        while (true) {
            try {
                num = Integer.parseInt(getValue(s));
                if (num <= 0) {
                    System.err.println("Enter number >0 ");
                } else {
                    return num;
                }
            } catch (Exception e) {
                System.err.println(msg);
            }
        }
    }

    public double checkInputDouble(String s, String msg) {
        double num = 0;
        while (true) {
            try {
                num = Double.parseDouble(getValue(s));
                if (num <= 0) {
                    System.err.println("Enter number > 0 ");
                } else {
                    return num;
                }
            } catch (Exception e) {
                System.err.println(msg);
            }
        }
    }

    public boolean checkTFDouble(String s) {
        try {
            double num = Double.parseDouble(s);
            if (num > 0) {
                return true;
            } else {
                System.err.println("Enter number > 0");
                return false;
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format!");
            return false;
        }
    }

    public String checkInputString2(String s, String msg) {
        while (true) {
            String input = getValue(s).trim();
            if (input.isEmpty()) {
                System.err.println("Non Empty!");
            } else if (input.matches("[a-zA-Z0-9 ]+")) {
                return capLock(input);
            } else {
                System.err.println(msg);
            }
        }
    }

    public static String capLock(String input) {
        String[] words = input.trim().split("\\s+");
        StringBuilder capitalized = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                capitalized.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }
        return capitalized.toString().trim();
    }

    public boolean checkInputYN(String s, String msg) {
        while (true) {
            try {
                String result = getValue(s).trim();
                if (result.equalsIgnoreCase("Y")) {
                    return true;
                }
                if (result.equalsIgnoreCase("N")) {
                    return false;
                }
                System.err.println(msg);
            } catch (Exception e) {
                System.err.println("An error occurred: " + e.getMessage());
            }
        }
    }

    public String checkWithin4(String s, String pattern) {
        String id;
        while (true) {
            System.out.print(s + ": ");
            id = in.nextLine().trim();
            if (id.matches(pattern)) {
                return id;
            }
        }
    }

    public boolean checkTFInput(String s, String pattern) {
        if (s == null || !s.matches(pattern)) {
            System.err.println("Invalid format for input: " + s);
            return false;
        }
        return true;
    }

    public LocalDate checkLocalDate(String s, String msg, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        while (true) {
            System.out.print(s + ": ");
            String dateInput = in.nextLine().trim();
            try {
                LocalDate date = LocalDate.parse(dateInput, formatter);
                return date;
            } catch (Exception e) {
                System.err.println(msg);
            }
        }
    }

    public LocalDate checkDOB(String s, String msg, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        while (true) {
            System.out.print(s + ": ");
            String dateInput = in.nextLine().trim();
            try {
                LocalDate date = LocalDate.parse(dateInput, formatter);
                if (isAdult(date)) {
                    return date;
                } else {
                    System.err.println("The person must be at least 18 years old !");
                    System.out.println("Please enter again:");
                }
            } catch (Exception e) {
                System.err.println(msg);
            }
        }
    }

    public boolean isAdult(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears() >= 18;
    }

}
