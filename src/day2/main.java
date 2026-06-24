package day2;
import java.util.Scanner;
public class main {
    static void main() {

        Scanner sc=new Scanner(System.in);
        //1.to create a array
        int[] arr=new int[]{1,2,3,4,5,6};


        //2.to print array element
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        //3.to print the element in reverse order
        for(int i=arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }

        //4 user input
        int[] Array=new int[5];
        for(int i=0;i<Array.length;i++){
            Array[i]=sc.nextInt();
        }

        //5sum of the element in a array
        int sum=0;
        int[] Arr=new int[]{1,2,3,4,5};
//        sum=sum+Arr[0];
//        sum=sum+Arr[1];
//        sum=sum+Arr[2];
//        sum=sum+Arr[3];
//        sum=sum+Arr[4];
        for(int i=0;i<Arr.length;i++){
            sum=sum+Arr[i];
        }
        //6 find the largest element in an array
        int max=Integer.MIN_VALUE;
        for(int i=0;i<Arr.length;i++){
            if(Arr[i]>max){
                max=Arr[i];
            }
        }
        System.out.println(max);

        //7.find the minimum element in an array
        int min= Integer.MAX_VALUE;
        for(int i=0;i<Arr.length;i++){
            if(Arr[i]<min){
                min=Arr[i];
            }
        }
        System.out.println(min);


        //8print the event element in an array
        int[] evenarr=new int[]{5,6,4,3,8,3};
        for(int i=0;i<evenarr.length;i++){
            if(evenarr[i]%2==0){
                System.out.println(evenarr[i]);
            }
        }

        int i=0;
        do{
            System.out.println(-++i + " ");
        }while(i<=5);
    }
}
