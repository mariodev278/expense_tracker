import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Expense expense = new Expense(0, 2,"gay", Category.BOOKS);

        int option;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("---- OPTIONS ----");
            System.out.println("-1- to add");
            System.out.println("-2- to list");
            System.out.println("-3- to delete");
            System.out.println("-4- summary");
            System.out.println("-5- exit");

            System.out.print("Write your option: ");
            option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 1 -> System.out.println("hey");
                case 2 -> System.out.println("h");
                case 3 -> System.out.println("ho");
                case 4 -> System.out.println("lk");
                case 5 -> System.out.println("exit");
                default -> System.out.println("wrong number");
            }

        } while (option != 5);

        System.out.println(expense.toString());

    }
}
