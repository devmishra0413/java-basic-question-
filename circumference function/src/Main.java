import java.util.Scanner;
public class Main{
    public static Float Circumference(float r){
        return 2 * 3.14f * r;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        float r= sc.nextFloat();
        System.out.print(Circumference(r));
    }
}
