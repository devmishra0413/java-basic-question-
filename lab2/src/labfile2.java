public class labfile2 {


    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Usage: java SumCalculator <number1> <number2>");
            return;
        }

        int num1;
        int num2;


        try {
            num1 = Integer.parseInt(args[0]);
            num2 = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.out.println("Error: Both arguments must be valid integer numbers.");
            System.out.println("Usage: java SumCalculator <number1> <number2>");
            return;
        }


        int sum = num1 + num2;


        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    }
}