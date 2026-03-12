import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int a=1;
        while (a==1){
            System.out.println("enter marks");
            int marks=sc.nextInt();
            if(marks>=90){
                System.out.println("this is good");
            }
            else if (marks<=89 && marks>=60 ) {
                System.out.println("this is also good");
            }
            else {
                System.out.println("you are done");
            }
            System.out.printf("type 1 to enter marks 1 more time \ntype 0 to stop");
            a = sc.nextInt();
        }
    }
}