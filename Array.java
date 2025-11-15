public class Array {
    //LARGEST ELEMENT IN AN ARRAY
    public static void largest(){
        int arr[]={1,4,6,2,8};
        int lar=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[j]>arr[i]){
                    lar=arr[j];
                }
            }
        }
        System.out.println(lar);
    }
    //SMALLEST ELEMENT IN AN ARRAY
     public static void smallest(){
        int arr[]={1,4,6,2,8};
        int small=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<small){
                small=arr[i];
            }
            // for(int j=i+1;j<arr.length;j++){
            //     if(arr[j]<=arr[i]){
            //         small=arr[j];
            //     }
            // }
        }
        System.out.println(small);
    }
    //AVERAGE AND SUM OF ELEMENTS IN AN ARRAY
    public static void arraysum(){
        int arr[]={2,4,3,19,7,9};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        int avg= sum/arr.length;
        System.out.println(sum);
        System.out.println(avg);
    }
    public static void count(){
        int count=0;
        int arr[]={1,3,5,7,2,4,8};
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count+=1;
            }
        }
        System.out.println("count of even numbers in the array: "+count);
        System.out.println("count of odd numbers in the array: "+(arr.length-count));
    }
    //COPYING ELEMENTS OF AN ARRAY
    public static void copy(){
        int arr1[]={1,2,5,6,7,3,2};
        int arr2[]=new int[arr1.length];
        System.out.print("[");
        for(int i=0;i<arr1.length;i++){
            arr2[i]=arr1[i];
            System.out.print(arr2[i]);
            if(i<arr1.length-1) System.out.print(", ");
        }
        System.out.println("]");
    }
    //REVERSE ELEMENTS OF AN ARRAY
    public static void reverse(){
        int arr1[]={1,2,5,6,7,3,2};
        int arr2[]=new int[arr1.length];
        System.out.print("[");
        for(int i=arr1.length-1;i>=0;i--){
            arr2[i]=arr1[i];
            System.out.print(arr2[i]);
            if(i>0) System.out.print(", ");
        }
        System.out.println("]");
    }
    public static void twoArrays(){
        int arr1[]={1,3,25,6,4,9,5};
        int arr2[]={23,4,6,48,1,7,3};
        int len=arr1.length;
        char c[]={'a','c','a','f'};
        char d[]={'e','g','a','c'};
        int ch[]=new int[26];
        for(int i=0;i<c.length;i++){
            // for(int j=0;j<c.length;j++){
            //     ch[d[i]-'a']++;
                ch[c[i]-'a']++;
                //ch[d[i]-'a']++;
                // if(ch[i]>1){
                //     System.out.println(ch[i]);
                // }
           // }
        }
        for (int i : ch) {
            System.out.print(ch+" ");
        }
        // for(int i=0;i<ch.length;i++){
            
        // }
        // for(int i:ch){
        //     System.out.print(i+" ");
        // }
        // System.out.println();
        // for(int i=0;i<d.length;i++){
        //     ch[d[i]-'a']++;

            // if (ch[i]>=1) {
                // System.out.print(ch[i]+" ");
            // }
        //}
        // for (int i: ch) {
            // System.err.print(i+" ");
        // }
        // for(int i=0;i<c.length;i++){
        //     for(int j=0;j<c.length;j++){
        //         if(c[i]==d[j]){
        //             System.out.print(" "+d[j]);
        //         }
        //     }
        // }  

    }
    
    public static void main(String[] args) {
        twoArrays();
        //reverse();
        //copy();
        //count();
        //arraysum();
        //smallest();
        //largest();
    }
    
}
