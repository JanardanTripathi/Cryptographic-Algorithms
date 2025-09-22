package crypto_lab;
//import java.util.Random;
import java.util.Scanner;
//import java.util.random.*;
public class diffie {
    private static long computesecret(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % mod;
            }
            exp = exp >> 1;
            base = (base * base) % mod;
        }
        return result;
    }

    // private static boolean isPrime(long num) {
    //     if (num <= 1) return false;
    //     for (int i = 2; i <= Math.sqrt(num); i++) {
    //         if (num % i == 0) return false;
    //     }
    //     return true;
    // }

    public static void main(String[] args) {
        long P, G, a, b, x, y, ka, kb;
        Scanner sc = new Scanner(System.in);
        //Random random=new Random();
        System.out.println("Enter A Prime number P:");
        P = sc.nextLong();
        System.out.println("p:"+P);
        // while (true) {
        //     System.out.print("Enter the public key P: ");
        //     P = sc.nextLong();
        //     if (isPrime(P)) {
        //         break;
        //     } else {
        //         System.out.println(P + " is not prime.\nPlease enter another number.");
        //     }
        // }

        System.out.print("Enter the primitive root G: ");
        G = sc.nextLong();
        System.out.print("Enter the private key of sender (a): ");
        a = sc.nextLong();
        System.out.print("Enter the private key of receiver (b): ");
        b = sc.nextLong();

        x = computesecret(G, a, P);
        y = computesecret(G, b, P);

        ka = computesecret(y, a, P);
        kb = computesecret(x, b, P);

        System.out.println("Secret key for sender is: " + ka);
        System.out.println("Secret key for receiver is: " + kb);

        if (ka == kb) {
            System.out.print("The message transmit successfully without data breach");
        } else {
            System.out.print("Data breach is happened.");
        }

        sc.close();
    }
}
