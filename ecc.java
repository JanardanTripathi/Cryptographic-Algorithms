// package crypto_lab;
// import java.math.BigInteger;
// import java.util.*;
// public class ecc {
//     private static final BigInteger G = new BigInteger("123456789");


//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("choose A's private key:");
//         BigInteger a=sc.nextBigInteger();
//         System.out.print("choose B's private key:");
//         BigInteger b=sc.nextBigInteger();
//         //BigInteger G=new BigInteger("G"); 
//         //calculation of public key
//         BigInteger A= a.multiply(G);
//         BigInteger B= b.multiply(G);

//         System.out.print("public key of A:"+A);
//         System.out.println();
//         System.out.print("public key of B:"+B);
//         System.out.println();
//         //calculation of shared public key
//         BigInteger k1=B.multiply(a);
//         BigInteger k2=A.multiply(b);

//         System.out.print("shared public key for user A is:"+k1);
//         System.out.println();
//         System.out.print("shared public key for user B is:"+k2);
//         System.out.println();
        
//         if(k1.equals(k2)){
//             System.out.print("communication happen without data breach.");
//         }
//         sc.close();

//     }
// }
package crypto_lab;
import java.math.BigInteger;
import java.util.Scanner;

public class ecc {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take curve parameters from user
        System.out.print("Enter curve parameter a: ");
        BigInteger a = sc.nextBigInteger();
        System.out.print("Enter curve parameter b: ");
        BigInteger b = sc.nextBigInteger();
        System.out.print("Enter prime modulus p: ");
        BigInteger p = sc.nextBigInteger();

        // Take generator point from user
        System.out.print("Enter x-coordinate of generator point G: ");
        BigInteger gx = sc.nextBigInteger();
        System.out.print("Enter y-coordinate of generator point G: ");
        BigInteger gy = sc.nextBigInteger();

        // Take private keys
        System.out.print("Enter A's private key: ");
        BigInteger aPriv = sc.nextBigInteger();
        System.out.print("Enter B's private key: ");
        BigInteger bPriv = sc.nextBigInteger();

        // Calculate public keys
        BigInteger[] A = scalarMultiply(gx, gy, aPriv, a, p);
        BigInteger[] B = scalarMultiply(gx, gy, bPriv, a, p);

        System.out.println("Public key of A: (" + A[0] + ", " + A[1] + ")");
        System.out.println("Public key of B: (" + B[0] + ", " + B[1] + ")");

        // Calculate shared keys
        BigInteger[] sharedA = scalarMultiply(B[0], B[1], aPriv, a, p);
        BigInteger[] sharedB = scalarMultiply(A[0], A[1], bPriv, a, p);

        System.out.println("Shared key at A: (" + sharedA[0] + ", " + sharedA[1] + ")");
        System.out.println("Shared key at B: (" + sharedB[0] + ", " + sharedB[1] + ")");

        if (sharedA[0].equals(sharedB[0]) && sharedA[1].equals(sharedB[1])) {
            System.out.println("Secure communication established.");
        } else {
            System.out.println("Key mismatch.");
        }

        sc.close();
    }

    // Elliptic Curve Point Addition
    static BigInteger[] pointAdd(BigInteger x1, BigInteger y1, BigInteger x2, BigInteger y2, BigInteger a, BigInteger p) {
        if (x1 == null || y1 == null) return new BigInteger[]{x2, y2}; // Point at infinity
        if (x2 == null || y2 == null) return new BigInteger[]{x1, y1};

        if (x1.equals(x2) && y1.equals(p.subtract(y2).mod(p))) {
            return new BigInteger[]{null, null}; // Point at infinity
        }

        BigInteger lambda;
        if (x1.equals(x2) && y1.equals(y2)) {
            // Point doubling
            BigInteger num = x1.pow(2).multiply(BigInteger.valueOf(3)).add(a);
            BigInteger den = y1.multiply(BigInteger.valueOf(2)).modInverse(p);
            lambda = num.multiply(den).mod(p);
        } else {
            // Regular addition
            BigInteger num = y2.subtract(y1);
            BigInteger den = x2.subtract(x1).modInverse(p);
            lambda = num.multiply(den).mod(p);
        }

        BigInteger xr = lambda.pow(2).subtract(x1).subtract(x2).mod(p);
        BigInteger yr = lambda.multiply(x1.subtract(xr)).subtract(y1).mod(p);

        return new BigInteger[]{xr, yr};
    }

    // Scalar Multiplication: k * (x, y)
    static BigInteger[] scalarMultiply(BigInteger x, BigInteger y, BigInteger k, BigInteger a, BigInteger p) {
        BigInteger[] result = {null, null}; // Point at infinity
        BigInteger[] addend = {x, y};

        while (k.signum() > 0) {
            if (k.testBit(0)) {
                result = pointAdd(result[0], result[1], addend[0], addend[1], a, p);
            }
            addend = pointAdd(addend[0], addend[1], addend[0], addend[1], a, p);
            k = k.shiftRight(1);
        }

        return result;
    }
}
