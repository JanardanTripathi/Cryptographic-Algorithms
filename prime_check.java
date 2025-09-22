package crypto_lab;
import java.util.Scanner;

public class prime_check {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number to check:");
        int num=sc.nextInt();
        boolean flag=false;
        for(int i=2;i<num;i++){
           if(num%i==0){
            flag=true;
           }
        }
        if(flag==true){
            System.out.println(num+" is not prime.");
        }
        else{
            System.out.println(num+" is prime.");
        }
        sc.close();
    }

}
