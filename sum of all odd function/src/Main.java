import java.util.Scanner;
class Main{
    public static int Sumodd(int a ) {
        int sum = 0;
        for (int i = 1; i<= a; i++) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a= sc.nextInt();
        int result=Sumodd(a);
        System.out.print(result);
    }
}