//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
public class Main {
    public static void main(String[] args) {
        int n=5;
        for (int i = 1; i <= n; i++) {
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        int d=5;
        for (int i =d; i>=1; i--) {
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        int e=5;
        int k=1;
        for (int i = 1; i <=e; i++) {
            for(int j=1;j<=i;j++){
                System.out.print(k+" ");
                k++;
            }
            System.out.println();
        }
    }
}