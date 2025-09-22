package crypto_lab;

import java.util.Scanner;

public class railfence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter key: ");
        String key = sc.nextLine().toUpperCase();
        System.out.print("Enter text to encrypt: ");
        String ctext = sc.nextLine().toUpperCase();

        String expandedKey = expandKey(key, ctext.length());


        String encryptedText = encrypt(ctext, expandedKey);

        System.out.println("Encrypted text: " + encryptedText);
        sc.close();
    }


    public static String expandKey(String key, int length) {
        StringBuilder expandedKey = new StringBuilder();
        for (int i = 0; i < length; i++) {
            expandedKey.append(key.charAt(i % key.length())); 
        }
        return expandedKey.toString();
    }

    public static String encrypt(String text, String key) {
        StringBuilder encryptedText = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);

            if (Character.isLetter(currentChar)) { 
                int shift = key.charAt(i) - 'A'; 
                char encryptedChar = (char) ((currentChar - 'A' + shift) % 26 + 'A');
                encryptedText.append(encryptedChar);
            } else {
                encryptedText.append(currentChar);
            }
        }
        return encryptedText.toString();
    }
}
