package day1;

public class armstrong_number {
    static void main() {
        int num=153;
        int count=0;
        int temp=num;
        while(num!=0){
            num=num/10;
            count++;
        }
        num=temp;
        int sum=0;
        while(num!=0){
            int last=num%10;
            sum+=Math.pow(last,count);
            num=num/10;

        }
        if(sum==temp){
            System.out.println("armstrong number");
        }else{
            System.out.println("not a armstrong number");
        }
    }
}
