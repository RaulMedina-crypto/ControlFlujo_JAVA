import java.util.Scanner;

public class MovieDiscounts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age;
        age = in.nextInt();
        int price = 7;
        double discount;
        int qty;
        double total;

        if (age < 60 && age > 5) {
            discount = price;
            System.out.println("Ticket price: $ " + discount);
        } else if (age > 60 && age < 100) {
            discount = price - (price * 0.55);
            System.out.printf("Ticket price:  $ %.2f ", discount);
        } else if (age > 0 && age < 5) {
            discount = price - (price * 0.60);
            System.out.printf("Ticket price:  $ %.2f ", discount);
        } else {
            discount = 0;
            System.out.println("Ingrese una edad válida");
        }
        System.out.println("");
        System.out.println("Write the quantity of tickets you want tu buy:");
        Scanner ip = new Scanner(System.in);
        System.out.print("Tickets: ");
        qty = ip.nextInt();

            if (qty >= 2) {
                total = (qty * discount) - ((qty * discount) * 0.30);
                System.out.printf("The total is: $%.2f ", total);
            } else {
                System.out.println("The total is: $  " + discount);
            }
    }
}
