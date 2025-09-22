package crypto_lab;

import java.math.BigInteger;
import java.util.*;

public class rsa {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter prime number p: ");
        BigInteger p = sc.nextBigInteger();
        System.out.print("Enter prime number q: ");
        BigInteger q = sc.nextBigInteger();

        BigInteger n = p.multiply(q);
        BigInteger phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));

        BigInteger e = new BigInteger("65537");
        if (!e.gcd(phi).equals(BigInteger.ONE)) {
            for (e = new BigInteger("2"); e.compareTo(phi) < 0; e = e.add(BigInteger.ONE)) {
                if (e.gcd(phi).equals(BigInteger.ONE)) {
                    break;
                }
            }
        }

        BigInteger d = e.modInverse(phi);

        System.out.println("\nPublic Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");

        System.out.print("\nEnter a message in integer to encrypt: ");
        BigInteger message = sc.nextBigInteger();
        BigInteger encrypted = encrypt(message, e, n);
        System.out.println("Encrypted Message: " + encrypted);

        BigInteger decrypted = decrypt(encrypted, d, n);
        System.out.println("Decrypted Message: " + decrypted);

        sc.close();
    }

    static BigInteger encrypt(BigInteger message, BigInteger e, BigInteger n) {
        return message.modPow(e, n);
    }

    static BigInteger decrypt(BigInteger cipher, BigInteger d, BigInteger n) {
        return cipher.modPow(d, n);
    }
}
