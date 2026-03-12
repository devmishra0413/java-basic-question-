import java.util.Scanner;
class Main{
    public static void printGreator(int a, int b) {
        if (a>b){
            System.out.print(a+" is greator");
        }
        else {
            System.out.print(b+" is greator");
        }
        return ;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();
        printGreator(a,b);
    }
}