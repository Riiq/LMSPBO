package com.lms.util;

import java.util.Scanner;

public class InputHelper {
    private static Scanner scanner = new Scanner(System.in);

    // Validasi String tidak boleh kosong
    public static String getString(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt + ": ");
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Error: Input tidak boleh kosong!");
        }
    }

    // Validasi Angka (Error handling jika input string)
    public static int getInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                String str = scanner.nextLine().trim();
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                System.out.println("Error: Harap masukkan angka yang valid!");
            }
        }
    }

    // Validasi konfirmasi Yes/No
    public static boolean getConfirmation(String prompt) {
        while (true) {
            String input = getString(prompt + " (y/n)").toLowerCase();
            if (input.equals("y")) return true;
            if (input.equals("n")) return false;
            System.out.println("Error: Ketik 'y' atau 'n'.");
        }
    }
}