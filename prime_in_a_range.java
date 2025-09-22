package crypto_lab;
import java.util.*;
public class prime_in_a_range {
    // public static void printPrime(int lo, int hi){
    //     if(lo == 2){
    //         System.out.println(2+" is prime.");
    //         System.out.println(3+" is prime.");
    //         System.out.println(4+" is not prime.");
    //         lo = 5;
    //     }
    //     if(lo == 3){
    //         System.out.println(3+" is prime.");
    //         System.out.println(4+" is not prime.");
    //         lo = 5;
    //     }
    //     while(lo <= hi){
    //         boolean flag = false;
    //         for(int i=2;i<=Math.sqrt(lo);i++){
    //             if(lo%i==0){
    //              flag=true;
    //              break;
    //             }
    //         }
    //          if(flag==true){
    //              System.out.println(lo+" is not prime.");
    //          }
    //          else{
    //              System.out.println(lo+" is prime.");
    //          }
    //          lo++;
    //     }
    //     return;
    // }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=0;
        System.out.print("enter number:");
        int num=sc.nextInt();
        boolean flag=false;
        for(int i=2;i<num;i++){
           if(num%i==0){
            flag=true;
            break;
           }
        }
        if(flag==true){
            System.out.println(num+" is not prime.");
        }
        else{
            System.out.println(num+" is prime.");
        }
        int temp=num;
        while(num>0){
            num=num/2;
            count++;
            
        }
        System.out.println(temp+" is needed "+count+" bits");
        int min=(int) Math.pow(2,count-1);
        int max=(int) Math.pow(2,count);
        System.out.println("min is:"+min);
        System.out.println("max is:"+max);

        // printPrime(min, max-1);
        int i=2;
        while(min <= max){
                    flag = false;
                    for(i=2;i<=Math.sqrt(min);i++){
                        if(min%i==0){
                         flag=true;
                         break;
                        }
                    }
                     if(flag==false){
                         System.out.println(min);
                     }
                    //  else{
                    //      System.out.println(min+" is prime.");
                    //  }
                     min++;
                }
        // while(i<max){
        //     //System.out.println("i="+i);
        //     for(j=min;j<max;j++){
        //        //System.out.println("min="+min);
        //         if(i%j==0){
        //             break;
        //         }
        //     }
        //     if(i==j){
        //         System.out.println(j+" ");
        //     }
        //     i=i+1;
        sc.close();
    }
}