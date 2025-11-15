import java.util.Arrays;
public class BinarySearch {
    //Binary Search
   
    public static int binarySearch(int array[],int target){
        int high = array.length-1;
        int low =0;
        while(low<=high){
            int middle = low+(high-low)/2;
            int value = array[middle];
            System.out.println("middle : "+value);
            if(value<target) low=middle+1;
            else if(value>target) high=middle-1;
            else return middle;
        }
        return -1;
    }
    public static void main(String[] args) {
         int array[]=new int[100];
    int target= -7;
    for(int i =0;i<array.length;i++){
        array[i]=i;
    }
    int index= binarySearch(array,target);
    if (index == -1) {
        System.out.println(target +" not found");
    }
    else{
        System.out.println("Element Found at : "+index);
    }
        
    }
}
