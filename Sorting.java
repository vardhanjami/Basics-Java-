public class Sorting {
    //BUBBLE SORT
    public static void bubbleSort(){
        int temp=0;
        int array[]={3,5,7,9,6,1,2,4,8};
        for(int i=0;i<array.length-1;i++){
            for(int j=0;j<array.length-1;j++){
                if(array[j]<array[j+1]){
                    temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }
        }
        for (int i : array) {
            System.out.print(i);
        }
        System.out.println();
    }
    //SELECTION SORT
    public static void selectionSort(){
        int arr[]={4,6,5,1,9,8,3,2,7};
        
        for(int i=0;i<arr.length-1;i++){
            int min=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
        for (int i : arr) {
            System.out.print(i);
        }
    }
    //INSERTION SORT
    public static void insertionSort(){
        int arr[]={2,6,5,7,8,1,9,4,3};
        for(int i=1;i<arr.length;i++){
            int temp=arr[i];
            int j =i-1;
            while(j>=0&&arr[j]>temp){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=temp;
        }
        for(int i : arr){
            System.out.print(i);
        }

    }
    
   
    public static void main(String []args){
        //insertionSort();
        //selectionSort();
        //bubbleSort();

    }
    
}