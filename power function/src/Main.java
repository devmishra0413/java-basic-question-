import java.util.Scanner;
public class Main{
    public static double Power(double x, double n){
        return Math.pow(x, n);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double x= sc.nextDouble();
        double n= sc.nextDouble();
        double result=Power(x,n);
        System.out.print(result);
    }
}