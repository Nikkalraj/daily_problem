package day1;

import java.util.Scanner;
public class  Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int arrsize=sc.nextInt();
        int arr2size=sc.nextInt();
        int[] arr=new int[arrsize];
        int[] arr2=new int[arr2size];
        for(int i=0;i<arrsize;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr2size;i++){
            arr2[i]=sc.nextInt();
        }
        int[] newarr=new int[arrsize+arr2size];
        for(int i=0;i<arrsize;i++){
            newarr[i]=arr[i];
        }
        for(int i=0;i<arr2size;i++){
            newarr[arr.length+i]=arr2[i];
        }



    }
}

