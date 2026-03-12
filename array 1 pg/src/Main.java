import java .util.Scanner;
public class Main {
    public static void main(String[] args){
        int a[]={1,2,3,4} ;
        for (int i=0;i<a.length;i++) {
            System.out.print(a[i] + " ");
        }
        int []b=new int[3];
        for(int i=0;i<b.length;i++){
            Scanner sc=new Scanner(System.in);
            b[i]=sc.nextInt();
        }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i] + " "+b[i]);

        }
    }
}