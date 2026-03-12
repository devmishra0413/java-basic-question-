import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        String r="";
        for (int i=0;i<a.length();i++){
            if (a.charAt(i)=='@'){
                break;
            }
            r+=a.charAt(i);
        }
        System.out.println(r);
    }
}