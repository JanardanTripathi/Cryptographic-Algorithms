package crypto_lab;

import java.math.BigInteger;
import java.util.Scanner;

public class des {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the plaintext:");
        BigInteger pt=sc.nextBigInteger();
        System.out.println("enter key:");
        BigInteger key=sc.nextBigInteger();
        // int ct=pt.hashCode();
        // System.out.println(ct);
       BigInteger cip_text=pt.and(key);
       System.out.println("cipher text:"+cip_text);

        sc.close();
    }
}
