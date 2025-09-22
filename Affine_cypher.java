package crypto_lab;

import java.util.*;
public class Affine_cypher {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        int a=sc.nextInt();
        System.out.println("Enter b:");
        int b=sc.nextInt();        
        System.out.println("Enter x:");
        int x=sc.nextInt();
        System.out.println("Enter m:");
        int m=sc.nextInt();
        sc.nextLine();
        int key=(a*x+b)%m;
        System.out.println("key:"+key);
        System.out.print("Enter the text to encrypt:");
        String ctext=sc.nextLine();
        char[] str=ctext.toCharArray();
        for(int i=0;i<ctext.length();i++){
            if(Character.isUpperCase(str[i])){
                str[i]=(char) ((str[i]-'A'+key)%26+'A');
            }
            if(Character.isLowerCase(str[i])){
                str[i]=(char) ((str[i]-'a'+key)%26+'a');
            }
        }
        System.out.print("Encrypted text:");
        for(int i=0;i<ctext.length();i++){
            System.out.print(str[i]);
        }
        sc.close();
    }
}
