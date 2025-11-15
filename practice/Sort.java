package practice;

import java.util.Arrays;

public class Sort {
    public static void SecondLargest(){
        int arr[]={45,67,12,9,54,87,92,92,92,2,35};
        //int temp=0;
        //Arrays.sort(arr);
        int ss=0;
        int small = arr[0];
        for(int i=0;i<arr.length;i++){ 
            if(arr[i]<small&&arr[i]>ss){
                ss=arr[i];
            }
            else if(arr[i]<small){
                ss=small;
                small=arr[i];
            }
           //System.out.println(small+" "+ss);
        }
        System.out.println(ss);
        // for(int i=0;i<arr.length-1;i++){
        //     for(int j=0;j<arr.length-1;j++){
        //         if(arr[j+1]<arr[j]){
        //             temp=arr[j];
        //             arr[j]=arr[j+1];
        //             arr[j+1]=temp;
        //         }
        //     }
        // }
        // for(int i: arr){
        //     System.out.print(i);
        // }
        // int slar=arr[arr.length-2];
        //System.out.println("Second Largest Number : "+slar);

    }
    public static void duplicates(){
        String name="ELEPHANT";
        int ch[]=new int[26];
        for(char c: name.toCharArray()){
            ch[c-'A']++;
        }
        for (int c : ch) {
            System.out.print(c+" ");
        }
        
    }

    public static void main(String[] args) {
        duplicates();
        //SecondLargest();
    }
}
