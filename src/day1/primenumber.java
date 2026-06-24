package day1;

import java.util.Scanner;
public class primenumber {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num<=1){
            System.out.println("not a prime");
            return;
        }
        for(int i=2;i<=num/2;i++){
            if(num%i==0){
                System.out.println("not a prime");
                return;
            }
        }
        System.out.println("prime number");
    }
}
