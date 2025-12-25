import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class CanteenOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====== CAMPUS CANTEEN ORDER SYSTEM ======");
        System.out.println("1. Biryani - ₹120");
        System.out.println("2. Dosa - ₹50");
        System.out.println("3. Fried Rice - ₹80");
        System.out.println("4. Noodles - ₹70");

        System.out.print("Select Food (1-4): ");
        int choice = sc.nextInt();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        int price = 0;
        String food = "";

        switch (choice) {
            case 1:
                food = "Biryani";
                price = 120;
                break;
            case 2:
                food = "Dosa";
                price = 50;
                break;
            case 3:
                food = "Fried Rice";
                price = 80;
                break;
            case 4:
                food = "Noodles";
                price = 70;
                break;
            default:
                System.out.println("Invalid Choice");
                return;
        }

        int total = price * qty;

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

        System.out.println("\n----- ORDER SUMMARY -----");
        System.out.println("Food Item : " + food);
        System.out.println("Quantity  : " + qty);
        System.out.println("Order Date: " + date);
        System.out.println("Order Time: " + time.withNano(0));
        System.out.println("Total Bill: ₹" + total);
        System.out.println("✔ Order Placed Successfully!");
    }
}
