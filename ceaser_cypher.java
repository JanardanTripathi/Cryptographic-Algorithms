package crypto_lab;

import java.util.*;

public class ceaser_cypher {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter key :");
        int key=sc.nextInt();
        sc.nextLine();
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
