import java.util.Scanner;

class UserInput {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = scn.nextLine();

        System.out.print("Enter age: ");
        int age = scn.nextInt();

        scn.nextLine(); // Consume leftover newline

        System.out.print("Enter Department: ");
        String department = scn.nextLine();

        System.out.println("My name is " + name +
                " and my age is " + age +
                ", and my Department is " + department);

        scn.close();
    }
}