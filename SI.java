import java.util.Scanner;

class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal amount: ");
        float p = sc.nextFloat();

        System.out.print("Enter Rate of interest: ");
        float r = sc.nextFloat();

        System.out.print("Enter Time in years: ");
        float t = sc.nextFloat();

        float si = (p * r * t) / 100;

        System.out.println("Simple Interest = " + si);

        sc.close();
    }
}