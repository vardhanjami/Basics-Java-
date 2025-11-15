public class Demo {
    public static int square(int n,int x){
        int sq=1;
        for(int i=0;i<x;i++){
            sq*=n;   
            System.out.println(sq);
        }
        return sq;
    }
    // public static int pow(int n){
    //     int x=1;
    //     for(int i=0;i<n;i++){
    //         x=2*x;
    //     }
    //     return x;
    // }
    public static void main(String[] args) {
        System.out.println(square(4,5));
       
    }
    
}
