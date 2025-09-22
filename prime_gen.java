package crypto_lab;

import java.util.Scanner;

public class prime_gen {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the range:");
        int range=sc.nextInt(),i=2,j;
        while(i<=range){
            for(j=2;j<range;j++){
                if(i%j==0){
                    break;
                }
            }
            if(j==i){
                System.out.print(j+" ");
            }
            i=i+1;
        }
        sc.close();
    }
}
