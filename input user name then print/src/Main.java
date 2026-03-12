import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number of names you want to print");
        int size= sc.nextInt();
        String []a=new String[size];
        for (int i=0;i<size;i++) {
            System.out.print("enter the name ");
            a[i]=sc.next();
        }
        for (int i=0;i<size;i++) {
            System.out.println(a[i]);
        }
    }
}