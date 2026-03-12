import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        sc.nextLine();
        String b[]=new String[size];
        int totsize=0;
        for (int i=0;i<size;i++){
            b[i]=sc.nextLine();
            totsize+=b[i].length();
        }
    System.out.println(totsize);
    }
}