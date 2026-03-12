import java.util.*;
23class Functions{
    public static int Csum(int a, int b){
        int sum=a+b;
        return sum;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.print(Csum(a,b));
    }
}
