import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
public class  Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int a=120;
        int b=72;
        int tempa=120;
        int tempb=72;
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        int gcd=a;
        int lcm=tempa*tempb/gcd;
        System.out.println(gcd);
        System.out.println(lcm);




    }
}

