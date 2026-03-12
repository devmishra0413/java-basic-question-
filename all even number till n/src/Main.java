import java.util.*;
public class Main{
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number upto you want to print even number");
        int a = sc.nextInt();
        for(int i=1;i<=a;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
    }
}
