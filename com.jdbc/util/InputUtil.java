package com.jdbc.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class InputUtil {

    private static final Scanner sc = new Scanner(System.in);

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static Scanner getScanner() {
        return sc;
    }

    public static LocalDate readDate() {
        System.out.print("Enter Date (dd-MM-yyyy): ");
        return LocalDate.parse(sc.nextLine(), formatter);
    }
}