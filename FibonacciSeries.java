import java.util.Scanner;

class fibonacciSeries {
    static void FibonacciSeries(int n){
        int a=0;
        int b=1;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
    }
}
 class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        fibonacciSeries.FibonacciSeries(n);

    }
}
