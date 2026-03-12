//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    int n=5;
    for(int i=1;i<=n;i++) {
        int space = n - i;
        for (int j = 1; j <= space; j++) {
            System.out.print(" ");
        }
        for (int k = i; k >= 1; k--) {
            System.out.print(k);
        }
        for(int j=2;j<=i ;j++){
            System.out.print(j);
        }
        System.out.println();
    }
    }
}