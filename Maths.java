//import java.math.*;
public class Maths {
    public static int factorial(int n){
        int fact=1;
        for(int i=n;i>=1;i--){
            fact=fact*i;
        }
        return fact;
    }
    //Count Digits
    public static int count(int n){
        int c=0;
        // String s=""+n;
        // c=s.length();
        // return c;
        while(n>0){
            n=n/10;
            c++;
        }
        return c;
    }
    public static int reverse(int n){
        int x=0;
        while(n>0){
            x=x*10+(n%10);
            n=n/10;
        }
        return x;
    }
    public static int ispalindrome(int n){
        int x=0;
        int num=n;
        while(n>0){
            x=x*10+(n%10);
            n=n/10;
        }
        //System.out.println(x);
        if(x==num){
            System.out.println("is palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }return num;
    }
    public static int ispirme(int n){
        int flag=1;
        if(n==2){
            System.out.println("is a prime number");
        }
        if(n<=1){
            System.out.println("not a prime");
        }
        for(int i=2;i<Math.sqrt(n);i++){
            if(n%i==0){
                System.out.println("is not prime");
                flag=0;
                break;
            }
            
        }
        if(flag==1){
              System.out.println(" is a prime");

        }
        return n;
    }
    public static int gcd(int a,int b){
        int gcd=1;
        for(int i=1;i<Math.min(a, b);i++){
            if(a%i==0&&b%i==0){
                gcd=i;
            }
        }return gcd;
        }
        public static void isArmstrong(int n){
            int arm=0;
            int num=n;
            String len=""+n;
            while(n>0){
                
                arm=arm+((int)Math.pow(n%10, len.length()));
                n=n/10;
            }
            if(arm==num){
                System.out.println(num+" is an armstrong number");
            }
            else{
                System.out.println(num+ " not an armstrong number");
            }
        }
        public static void fibonacci(){
            int a=0;
            int b=1;
            int fib =0;
            System.out.print(a+" "+b);
            for(int i=0;i<15;i++){
                fib=a+b;
                a=b;
                b=fib;
                System.out.print(" "+fib);
            }//return fib;
        }
    public static void main(String[] args) {
        fibonacci();
        //isArmstrong(123);
        //System.out.println(isArmstrong(153));
        //System.out.println(gcd(50, 52));
        //System.out.println(ispirme(33));
        //System.out.println(ispalindrome(121));
        //System.out.println(reverse(12354));
        //System.out.println(count(123));
        // System.out.println(factorial(5));
        // System.out.println(factorial(-1));
    }
}
