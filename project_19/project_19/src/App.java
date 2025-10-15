import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first value ");
        double num1 = sc.nextDouble();

        System.out.println("Enter the second value ");
        double num2 = sc.nextDouble();

        double sum = num1 + num2;
        double mul = num1 * num2;
        double min = num1 - num2;
        double div = num1 / num2;

        System.out.println("addition of two " + sum);
        System.out.println("multiplication of two " + mul);
        System.out.println("minus of two is " + min);
        System.out.println("div of two is " + div);
    }
}