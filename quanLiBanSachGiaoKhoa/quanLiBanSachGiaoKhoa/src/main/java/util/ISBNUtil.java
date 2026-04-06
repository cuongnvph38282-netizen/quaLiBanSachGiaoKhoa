/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author cuong
 */
public class ISBNUtil {
    public static boolean isValidISBN13(String isbn) {
        if (isbn == null) return false;

        isbn = isbn.replaceAll("-", "").trim();

        if (!isbn.matches("\\d{13}")) return false;

        int sum = 0;

        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn.charAt(i));

            if (i % 2 == 0) {
                sum += digit;
            } else {
                sum += digit * 3;
            }
        }

        int checkDigit = (10 - (sum % 10)) % 10;
        int lastDigit = Character.getNumericValue(isbn.charAt(12));

        return checkDigit == lastDigit;
    }
}
