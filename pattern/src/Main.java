import java.util.Scanner;
//public class Main{
//    public static void main(String[] args){
//        Scanner sc=new Scanner(System.in);
//        int n= sc.nextInt();
//      for (int i=1;i<=n;i++){
//           for (int j=0;j<=i;j++){
//               int sum=i+j;
//               if (sum%2==0){
//                   System.out.print("1");
//               }else {
//                   System.out.print("0");
//               }
//           }
//          System.out.println();
//      }
//    }
//}

public class Main{
//       public static void main (String[] args ){
//           Scanner sc= new Scanner(System.in );
//           int n=sc.nextInt();
//           for (int i=1;i<=n;i++){
//               int space=n-i;
//               for(int j=0;j<space;j++) {
//                   System.out.print(" ");
//               }
//               for(int k = i; k >= 1; k--) {
//
//                       System.out.print(k);
//                   }
//               for (int j=2;j<=i;j++){
//                   System.out.print(j);
//               }
//               System.out.println();
//           }
//
//       }
//}
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        for (int i=1;i<=n;i++){
            int space=n-i;
            for (int j=0;j<space;j++){
                System.out.print(" ");
            }
            for(int k=i;k>=1;k--){
                System.out.print("*");
            }
            for (int j=2;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i=n;i>=1;i--){
            int space=i-n;
            for (int j=space;j>=1;j--){
                System.out.print(" ");
            }
            for(int k=i;k>=1;k--){
                System.out.print("*");
            }
            for (int j=2;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

}