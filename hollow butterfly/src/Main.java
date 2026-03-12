public class Main{
    public static void main(String[] args)
    {
        int n=5;
        for(int i=1;i<=n;i++){
            System.out.println("* ");
            for(int j=0;j<=3;j++){
                System.out.print(" ");
            }
            int space=2*(n-i);
            for (int j=1;j<=space;j++){
                System.out.print(" ");
            }
        }
        for(int i=1;i<=n;i++) {
            System.out.println("* ");
            for(int j=0;j<=3;j++){
                System.out.print(" ");
            }
        }

    }
}